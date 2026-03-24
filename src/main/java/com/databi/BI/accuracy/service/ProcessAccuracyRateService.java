package com.databi.BI.accuracy.service;

import com.databi.BI.accuracy.vo.ProcessAccuracyRateVO;

import java.util.List;

/**
 * 追溯准确率服务接口
 * 视图：PROCESS_THROUGHPUT_VIEW2，主字段：AVG_ACCURACY_RATE
 */
public interface ProcessAccuracyRateService {

    List<ProcessAccuracyRateVO> findAll();

    List<ProcessAccuracyRateVO> findByDataLevel(String dataLevel);

    List<ProcessAccuracyRateVO> findLatestByFactory();
}
