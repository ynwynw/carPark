package com.example.controller;

import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.example.common.Result;
import com.example.common.config.AlipayConfig;
import com.example.entity.User;
import com.example.service.UserService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

/**
 * 支付宝支付控制器
 */
@RestController
@RequestMapping("/alipay")
public class AlipayController {

    @Resource
    private AlipayConfig alipayConfig;

    @Resource
    private UserService userService;

    /**
     * 获取支付配置信息
     */
    @GetMapping("/config")
    public Result getConfig() {
        Map<String, Object> config = new HashMap<>();
        config.put("sandboxEnabled", alipayConfig.getSandboxEnabled());
        return Result.success(config);
    }

    /**
     * 发起支付宝支付
     */
    @PostMapping("/pay")
    public Result pay(@RequestBody Map<String, Object> params) {
        try {
            // 获取当前环境配置
            AlipayConfig.AlipayEnvironment env = alipayConfig.getCurrentEnvironment();

            // 创建支付宝客户端
            AlipayClient alipayClient = new DefaultAlipayClient(
                    env.getGatewayUrl(),
                    env.getAppId(),
                    env.getPrivateKey(),
                    env.getFormat(),
                    env.getCharset(),
                    env.getAlipayPublicKey(),
                    env.getSignType()
            );

            // 创建支付请求
            AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();

            // 从配置文件中获取回调地址
            request.setReturnUrl(env.getReturnUrl());
            request.setNotifyUrl(env.getNotifyUrl());

            // 设置业务参数
            Map<String, Object> bizContent = new HashMap<>();
            bizContent.put("out_trade_no", params.get("outTradeNo")); // 商户订单号
            bizContent.put("total_amount", params.get("totalAmount")); // 订单金额
            bizContent.put("subject", params.get("subject")); // 订单标题
            bizContent.put("product_code", "FAST_INSTANT_TRADE_PAY"); // 产品码

            // 将业务参数转换为JSON字符串
            request.setBizContent(com.alibaba.fastjson.JSON.toJSONString(bizContent));

            // 调用SDK生成表单
            String form = alipayClient.pageExecute(request).getBody();

            return Result.success(form);
        } catch (AlipayApiException e) {
            e.printStackTrace();
            return Result.error("500", "支付宝支付发起失败：" + e.getMessage());
        }
    }

    /**
     * 支付宝同步回调（用户支付完成后跳转）
     */
    @GetMapping("/return")
    public String returnUrl(HttpServletRequest request) {
        try {
            // 获取支付宝返回的参数
            Map<String, String> params = new HashMap<>();
            Map<String, String[]> requestParams = request.getParameterMap();
            for (String name : requestParams.keySet()) {
                String[] values = requestParams.get(name);
                String valueStr = "";
                for (int i = 0; i < values.length; i++) {
                    valueStr = (i == values.length - 1) ? valueStr + values[i] : valueStr + values[i] + ",";
                }
                params.put(name, valueStr);
            }

            System.out.println("支付宝同步回调参数: " + params);

            // 这里可以验证签名，确保是支付宝返回的数据
            // 实际项目中应该进行签名验证

            String outTradeNo = params.get("out_trade_no"); // 商户订单号
            String tradeNo = params.get("trade_no"); // 支付宝交易号
            String totalAmount = params.get("total_amount"); // 付款金额
            String tradeStatus = params.get("trade_status"); // 交易状态

            System.out.println("订单号: " + outTradeNo + ", 交易号: " + tradeNo + ", 金额: " + totalAmount + ", 状态: " + tradeStatus);

            // 判断交易状态
            if ("TRADE_SUCCESS".equals(tradeStatus) || "TRADE_FINISHED".equals(tradeStatus)) {
                // 从订单号中提取用户ID
                String[] parts = outTradeNo.split("_");
                if (parts.length >= 2) {
                    Integer userId = Integer.parseInt(parts[1]);
                    Double amount = Double.parseDouble(totalAmount);

                    // 更新用户余额
                    User user = userService.selectById(userId);
                    if (user != null) {
                        user.setAccount(user.getAccount() + amount);
                        userService.updateById(user);
                        System.out.println("用户 " + userId + " 充值成功，金额: " + amount);
                    }
                }
            }

            // 重定向到前端页面
            AlipayConfig.AlipayEnvironment env = alipayConfig.getCurrentEnvironment();
            return "redirect:" + env.getReturnUrl() + "?status=success";
        } catch (Exception e) {
            e.printStackTrace();
            AlipayConfig.AlipayEnvironment env = alipayConfig.getCurrentEnvironment();
            return "redirect:" + env.getReturnUrl() + "?status=error";
        }
    }

    /**
     * 支付宝异步回调（支付宝服务器通知）
     */
    @PostMapping("/notify")
    public String notifyUrl(HttpServletRequest request) {
        try {
            // 获取支付宝POST过来的反馈信息
            Map<String, String> params = new HashMap<>();
            Map<String, String[]> requestParams = request.getParameterMap();
            for (String name : requestParams.keySet()) {
                String[] values = requestParams.get(name);
                String valueStr = "";
                for (int i = 0; i < values.length; i++) {
                    valueStr = (i == values.length - 1) ? valueStr + values[i] : valueStr + values[i] + ",";
                }
                params.put(name, valueStr);
            }

            // 这里应该进行签名验证，确保是支付宝发送的通知
            // 实际项目中必须进行签名验证

            String tradeStatus = params.get("trade_status");

            // 判断交易状态
            if ("TRADE_SUCCESS".equals(tradeStatus) || "TRADE_FINISHED".equals(tradeStatus)) {
                String outTradeNo = params.get("out_trade_no"); // 商户订单号
                String totalAmount = params.get("total_amount"); // 付款金额

                // 从订单号中提取用户ID
                String[] parts = outTradeNo.split("_");
                if (parts.length >= 2) {
                    Integer userId = Integer.parseInt(parts[1]);
                    Double amount = Double.parseDouble(totalAmount);

                    // 更新用户余额
                    User user = userService.selectById(userId);
                    if (user != null) {
                        user.setAccount(user.getAccount() + amount);
                        userService.updateById(user);
                    }
                }
            }

            return "success"; // 返回success告诉支付宝处理成功
        } catch (Exception e) {
            e.printStackTrace();
            return "fail"; // 返回fail告诉支付宝处理失败
        }
    }
}
