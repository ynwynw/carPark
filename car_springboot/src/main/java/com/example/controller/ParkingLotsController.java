package com.example.controller;

import com.example.common.Result;
import com.example.entity.ParkingLots;
import com.example.service.ParkingLotsService;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 停车场信息控制器
 */
@RestController
@RequestMapping("/parkingLots")
public class ParkingLotsController {

    @Resource
    private ParkingLotsService parkingLotsService;

    /**
     * 新增停车场
     */
    @PostMapping("/add")
    public Result add(@RequestBody ParkingLots parkingLots) {
        parkingLotsService.add(parkingLots);
        return Result.success();
    }

    /**
     * 根据ID删除停车场
     */
    @DeleteMapping("/delete/{id}")
    public Result deleteById(@PathVariable Integer id) {
        parkingLotsService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除停车场
     */
    @DeleteMapping("/delete/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        parkingLotsService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 更新停车场信息
     */
    @PutMapping("/update")
    public Result updateById(@RequestBody ParkingLots parkingLots) {
        parkingLotsService.updateById(parkingLots);
        return Result.success();
    }

    /**
     * 根据ID查询停车场
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        ParkingLots parkingLots = parkingLotsService.selectById(id);
        return Result.success(parkingLots);
    }

    /**
     * 查询所有停车场
     */
    @GetMapping("/selectAll")
    public Result selectAll(ParkingLots parkingLots) {
        List<ParkingLots> list = parkingLotsService.selectAll(parkingLots);
        return Result.success(list);
    }

    /**
     * 分页查询停车场
     */
    @GetMapping("/selectPage")
    public Result selectPage(ParkingLots parkingLots,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<ParkingLots> page = parkingLotsService.selectPage(parkingLots, pageNum, pageSize);
        return Result.success(page);
    }
}
