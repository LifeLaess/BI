package com.databi.BI.accuracy.service.impl;

import com.databi.BI.common.OracleMapConverter;
import com.databi.BI.accuracy.mapper.ProcessAccuracyRateMapper;
import com.databi.BI.accuracy.service.ProcessAccuracyRateService;
import com.databi.BI.accuracy.vo.ProcessAccuracyRateVO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 追溯准确率服务实现
 * 视图：PROCESS_THROUGHPUT_VIEW2，主字段：AVG_ACCURACY_RATE
 */
@Service
public class ProcessAccuracyRateServiceImpl implements ProcessAccuracyRateService {

    private final ProcessAccuracyRateMapper processAccuracyRateMapper;

    public ProcessAccuracyRateServiceImpl(ProcessAccuracyRateMapper processAccuracyRateMapper) {
        this.processAccuracyRateMapper = processAccuracyRateMapper;
    }

    @Override
    public List<ProcessAccuracyRateVO> findAll() {
        return processAccuracyRateMapper.selectAll().stream().map(this::toVo).collect(Collectors.toList());
    }

    @Override
    public List<ProcessAccuracyRateVO> findByDataLevel(String dataLevel) {
        return processAccuracyRateMapper.selectByDataLevel(dataLevel).stream().map(this::toVo).collect(Collectors.toList());
    }

    @Override
    public List<ProcessAccuracyRateVO> findLatestByFactory() {
        return processAccuracyRateMapper.selectLatestByFactory().stream().map(this::toVo).collect(Collectors.toList());
    }

    private ProcessAccuracyRateVO toVo(Map<String, Object> map) {
        return new ProcessAccuracyRateVO(OracleMapConverter.toSerializable(map));
    }
}
