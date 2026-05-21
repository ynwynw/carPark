package com.example.controller;

import cn.hutool.core.io.FileUtil;
import com.example.common.Result;
import com.example.entity.Vehicle;
import com.example.service.VehicleService;
import com.example.utils.BaiDuUtils;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.List;

/**
 * 车辆信息前端操作接口
 **/
@RestController
@RequestMapping("/vehicle")
public class VehicleController {

    @Resource
    private VehicleService vehicleService;

    @Resource
    private BaiDuUtils baiDuUtils;

    private static final String filePath = System.getProperty("user.dir") + "/files/";

    /**
     * 车牌识别接口
     */
    @PostMapping("/recognizePlate")
    public Result recognizePlate(MultipartFile file) {
        try {
            // 保存临时文件
            if (!FileUtil.isDirectory(filePath)) {
                FileUtil.mkdir(filePath);
            }
            String fileName = System.currentTimeMillis() + "-" + file.getOriginalFilename();
            String realFilePath = filePath + fileName;
            FileUtil.writeBytes(file.getBytes(), realFilePath);

            // 调用百度API识别车牌
            String plateNumber = baiDuUtils.plateLicense(realFilePath);

            // 删除临时文件
            FileUtil.del(realFilePath);

            if (plateNumber == null || plateNumber.isEmpty()) {
                return Result.error("车牌识别失败，请上传清晰的车牌图片");
            }

            return Result.success(plateNumber);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("车牌识别失败：" + e.getMessage());
        }
    }

    /**
     * 根据车牌号查询用户信息
     */
    @GetMapping("/getUserByPlate")
    public Result getUserByPlate(@RequestParam String plateNumber) {
        try {
            Vehicle vehicle = vehicleService.selectByPlateNumber(plateNumber);
            if (vehicle != null && vehicle.getUserId() != null) {
                return Result.success(vehicle);
            }
            return Result.error("未找到该车牌对应的用户");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody Vehicle vehicle) {
        vehicleService.add(vehicle);
        return Result.success();
    }

    /**
     * 删除
     */
    @DeleteMapping("/delete/{id}")
    public Result deleteById(@PathVariable Integer id) {
        vehicleService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        vehicleService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result updateById(@RequestBody Vehicle vehicle) {
        vehicleService.updateById(vehicle);
        return Result.success();
    }

    /**
     * 根据ID查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Vehicle vehicle = vehicleService.selectById(id);
        return Result.success(vehicle);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(Vehicle vehicle) {
        List<Vehicle> list = vehicleService.selectAll(vehicle);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(Vehicle vehicle,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Vehicle> page = vehicleService.selectPage(vehicle, pageNum, pageSize);
        return Result.success(page);
    }

}