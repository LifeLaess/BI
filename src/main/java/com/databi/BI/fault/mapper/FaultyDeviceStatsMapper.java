package com.databi.BI.fault.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 故障设备统计 Mapper
 * 视图：ZUJIAN_REN.V_FAULTY_DEVICE_STATS
 * DEVICE_NAME-设备名称, TOTAL_FAULT_COUNT-故障次数, DATA_LEVEL-WEEKLY/MONTHLY/YEARLY
 */
@Mapper
public interface FaultyDeviceStatsMapper {

    List<Map<String, Object>> selectAll();

    List<Map<String, Object>> selectByDataLevel(@Param("dataLevel") String dataLevel);

    /** 最新周/月/年各取故障TOP5 */
    List<Map<String, Object>> selectTop5ByLatestPeriod();

    /** 按工厂：每个工厂最新周/月/年各取故障TOP5，返回含 FACTORY_NAME，供前端按工厂筛选 */
    List<Map<String, Object>> selectTop5ByLatestPeriodByFactory();
}
