package com.databi.BI.throughput.service;

import com.databi.BI.throughput.vo.ProcessThroughputVO;

import java.util.List;

/**
 * 追溯直通率服务接口
 * 视图：PROCESS_THROUGHPUT_VIEW
 */
public interface ProcessThroughputService {

    List<ProcessThroughputVO> findAll();

    List<ProcessThroughputVO> findByDataLevel(String dataLevel);

    List<ProcessThroughputVO> findLatestByFactory();
}
