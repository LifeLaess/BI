package com.databi.BI.rfid.service.impl;

import com.databi.BI.common.OracleMapConverter;
import com.databi.BI.rfid.mapper.RfidReadRateSummaryMapper;
import com.databi.BI.rfid.service.RfidReadRateSummaryService;
import com.databi.BI.rfid.vo.RfidReadRateSummaryVO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * RFID 读率汇总服务实现
 */
@Service
public class RfidReadRateSummaryServiceImpl implements RfidReadRateSummaryService {

    private final RfidReadRateSummaryMapper rfidReadRateSummaryMapper;

    public RfidReadRateSummaryServiceImpl(RfidReadRateSummaryMapper rfidReadRateSummaryMapper) {
        this.rfidReadRateSummaryMapper = rfidReadRateSummaryMapper;
    }

    @Override
    public List<RfidReadRateSummaryVO> findAll() {
        List<Map<String, Object>> list = rfidReadRateSummaryMapper.selectAll();
        return list.stream().map(this::toVo).collect(Collectors.toList());
    }

    @Override
    public List<RfidReadRateSummaryVO> findByDataLevel(String dataLevel) {
        List<Map<String, Object>> list = rfidReadRateSummaryMapper.selectByDataLevel(dataLevel);
        return list.stream().map(this::toVo).collect(Collectors.toList());
    }

    @Override
    public List<RfidReadRateSummaryVO> findLatestByFactory() {
        List<Map<String, Object>> list = rfidReadRateSummaryMapper.selectLatestByFactory();
        return list.stream().map(this::toVo).collect(Collectors.toList());
    }

    private RfidReadRateSummaryVO toVo(Map<String, Object> map) {
        return new RfidReadRateSummaryVO(OracleMapConverter.toSerializable(map));
    }
}
