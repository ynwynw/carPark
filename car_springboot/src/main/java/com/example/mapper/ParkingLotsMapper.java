package com.example.mapper;

import com.example.entity.ParkingLots;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 停车场信息Mapper接口
 */
@Mapper
public interface ParkingLotsMapper {

    /**
     * 新增停车场
     */
    int insert(ParkingLots parkingLots);

    /**
     * 根据ID删除停车场
     */
    int deleteById(Integer id);

    /**
     * 更新停车场信息
     */
    int updateById(ParkingLots parkingLots);

    /**
     * 根据ID查询停车场
     */
    ParkingLots selectById(Integer id);

    /**
     * 查询所有停车场
     */
    List<ParkingLots> selectAll(ParkingLots parkingLots);
}
