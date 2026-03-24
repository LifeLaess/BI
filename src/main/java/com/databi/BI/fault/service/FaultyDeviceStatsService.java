package com.databi.BI.fault.service;

import com.databi.BI.fault.vo.FaultyDeviceStatsVO;

import java.util.List;

/**
 * 故障设备统计服务接口
 * 视图：V_FAULTY_DEVICE_STATS
 */
public interface FaultyDeviceStatsService {

    List<FaultyDeviceStatsVO> findAll();

    List<FaultyDeviceStatsVO> findByDataLevel(String dataLevel);

    List<FaultyDeviceStatsVO> findTop5ByLatestPeriod();

    /** 按工厂：每个工厂最新周/月/年各取故障TOP5，含 FACTORY_NAME 供前端按工厂筛选 */
    List<FaultyDeviceStatsVO> findTop5ByLatestPeriodByFactory();
}
