package com.databi.BI.basemetrics.service;

import com.databi.BI.basemetrics.vo.BaseMetricsVO;

import java.util.List;

/**
 * 基地指标汇总服务接口
 * 合并 TP8/TP9/TP10/TM5/TM6 的准确率(AVG_ACCURACY_RATE)和在线率
 * 按周(WEEKLY)、月(MONTHLY)、年(YEARLY)区分
 */
public interface BaseMetricsService {

    List<BaseMetricsVO> findLatestByFactory();

    /** 上周/上月/上年数据，用于环比比较 */
    List<BaseMetricsVO> findPreviousByFactory();

    List<BaseMetricsVO> findByDataLevel(String dataLevel);
}
