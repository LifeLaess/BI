package com.databi.BI.throughput.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 追溯直通率 Mapper
 * 视图：PROCESS_THROUGHPUT_VIEW
 * DATA_LEVEL: WEEKLY-周, MONTHLY-月, YEARLY-年
 */
@Mapper
public interface ProcessThroughputMapper {

    List<Map<String, Object>> selectAll();

    List<Map<String, Object>> selectByDataLevel(@Param("dataLevel") String dataLevel);

    List<Map<String, Object>> selectLatestByFactory();
}
