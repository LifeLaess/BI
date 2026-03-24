package com.databi.BI.throughput.service.impl;

import com.databi.BI.common.OracleMapConverter;
import com.databi.BI.throughput.mapper.ProcessThroughputMapper;
import com.databi.BI.throughput.service.ProcessThroughputService;
import com.databi.BI.throughput.vo.ProcessThroughputVO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 追溯直通率服务实现
 */
@Service
public class ProcessThroughputServiceImpl implements ProcessThroughputService {

    private final ProcessThroughputMapper processThroughputMapper;

    public ProcessThroughputServiceImpl(ProcessThroughputMapper processThroughputMapper) {
        this.processThroughputMapper = processThroughputMapper;
    }

    @Override
    public List<ProcessThroughputVO> findAll() {
        return processThroughputMapper.selectAll().stream().map(this::toVo).collect(Collectors.toList());
    }

    @Override
    public List<ProcessThroughputVO> findByDataLevel(String dataLevel) {
        return processThroughputMapper.selectByDataLevel(dataLevel).stream().map(this::toVo).collect(Collectors.toList());
    }

    @Override
    public List<ProcessThroughputVO> findLatestByFactory() {
        return processThroughputMapper.selectLatestByFactory().stream().map(this::toVo).collect(Collectors.toList());
    }

    private ProcessThroughputVO toVo(Map<String, Object> map) {
        return new ProcessThroughputVO(OracleMapConverter.toSerializable(map));
    }
}
