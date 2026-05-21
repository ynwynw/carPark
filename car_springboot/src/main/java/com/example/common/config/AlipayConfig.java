package com.example.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 支付宝配置类
 */
@Data
@Component
@ConfigurationProperties(prefix = "alipay")
public class AlipayConfig {

    /**
     * 是否启用沙箱环境
     */
    private Boolean sandboxEnabled;

    /**
     * 沙箱环境配置
     */
    private AlipayEnvironment sandbox;

    /**
     * 生产环境配置
     */
    private AlipayEnvironment production;

    /**
     * 获取当前环境配置
     */
    public AlipayEnvironment getCurrentEnvironment() {
        return sandboxEnabled ? sandbox : production;
    }

    @Data
    public static class AlipayEnvironment {
        /**
         * 支付宝网关地址
         */
        private String gatewayUrl;

        /**
         * 应用ID
         */
        private String appId;

        /**
         * 商户私钥
         */
        private String privateKey;

        /**
         * 支付宝公钥
         */
        private String alipayPublicKey;

        /**
         * 签名类型
         */
        private String signType;

        /**
         * 字符编码
         */
        private String charset;

        /**
         * 返回格式
         */
        private String format;

        /**
         * 同步回调地址
         */
        private String returnUrl;

        /**
         * 异步通知地址
         */
        private String notifyUrl;
    }
}
