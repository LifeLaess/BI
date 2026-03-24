package com.databi.BI.fault.service.impl;

import com.databi.BI.common.OracleMapConverter;
import com.databi.BI.fault.mapper.FaultyDeviceStatsMapper;
import com.databi.BI.fault.service.FaultyDeviceStatsService;
import com.databi.BI.fault.vo.FaultyDeviceStatsVO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 故障设备统计服务实现
 */
@Service
public class FaultyDeviceStatsServiceImpl implements FaultyDeviceStatsService {

    private final FaultyDeviceStatsMapper faultyDeviceStatsMapper;

    public FaultyDeviceStatsServiceImpl(FaultyDeviceStatsMapper faultyDeviceStatsMapper) {
        this.faultyDeviceStatsMapper = faultyDeviceStatsMapper;
    }

    @Override
    public List<FaultyDeviceStatsVO> findAll() {
        return faultyDeviceStatsMapper.selectAll().stream().map(this::toVo).collect(Collectors.toList());
    }

    @Override
    public List<FaultyDeviceStatsVO> findByDataLevel(String dataLevel) {
        return faultyDeviceStatsMapper.selectByDataLevel(dataLevel).stream().map(this::toVo).collect(Collectors.toList());
    }

    @Override
    public List<FaultyDeviceStatsVO> findTop5ByLatestPeriod() {
        return faultyDeviceStatsMapper.selectTop5ByLatestPeriod().stream().map(this::toVo).collect(Collectors.toList());
    }

    @Override
    public List<FaultyDeviceStatsVO> findTop5ByLatestPeriodByFactory() {
        return faultyDeviceStatsMapper.selectTop5ByLatestPeriodByFactory().stream().map(this::toVo).collect(Collectors.toList());
    }

    private FaultyDeviceStatsVO toVo(Map<String, Object> map) {
        return new FaultyDeviceStatsVO(OracleMapConverter.toSerializable(map));
    }
}
