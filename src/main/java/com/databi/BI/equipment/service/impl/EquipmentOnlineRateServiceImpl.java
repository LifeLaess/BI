package com.databi.BI.equipment.service.impl;

import com.databi.BI.common.OracleMapConverter;
import com.databi.BI.equipment.mapper.EquipmentOnlineRateMapper;
import com.databi.BI.equipment.service.EquipmentOnlineRateService;
import com.databi.BI.equipment.vo.EquipmentOnlineRateVO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 设备在线率服务实现
 * 合并三张视图：TP8(VIEWX+在线检测设备), TP9/TP10(VIEW_ONLINE+在线检测设备), TM5/TM6
 */
@Service
public class EquipmentOnlineRateServiceImpl implements EquipmentOnlineRateService {

    private final EquipmentOnlineRateMapper equipmentOnlineRateMapper;

    public EquipmentOnlineRateServiceImpl(EquipmentOnlineRateMapper equipmentOnlineRateMapper) {
        this.equipmentOnlineRateMapper = equipmentOnlineRateMapper;
    }

    @Override
    public List<EquipmentOnlineRateVO> findAll() {
        List<Map<String, Object>> list = new ArrayList<>();
        list.addAll(equipmentOnlineRateMapper.selectAllFromTp8());
        list.addAll(equipmentOnlineRateMapper.selectAllFromTp9Tp10());
        list.addAll(equipmentOnlineRateMapper.selectAllFromTm5Tm6());
        return list.stream().map(this::toVo).collect(Collectors.toList());
    }

    @Override
    public List<EquipmentOnlineRateVO> findByDataLevel(String dataLevel) {
        List<Map<String, Object>> list = new ArrayList<>();
        list.addAll(equipmentOnlineRateMapper.selectByDataLevelFromTp8(dataLevel));
        list.addAll(equipmentOnlineRateMapper.selectByDataLevelFromTp9Tp10(dataLevel));
        list.addAll(equipmentOnlineRateMapper.selectByDataLevelFromTm5Tm6(dataLevel));
        return list.stream().map(this::toVo).collect(Collectors.toList());
    }

    @Override
    public List<EquipmentOnlineRateVO> findLatestByFactory() {
        List<Map<String, Object>> list = new ArrayList<>();
        list.addAll(equipmentOnlineRateMapper.selectLatestByFactoryFromTp8());
        list.addAll(equipmentOnlineRateMapper.selectLatestByFactoryFromTp9Tp10());
        list.addAll(equipmentOnlineRateMapper.selectLatestByFactoryFromTm5Tm6());
        return list.stream().map(this::toVo).collect(Collectors.toList());
    }

    @Override
    public List<EquipmentOnlineRateVO> findAllFromAltViews() {
        List<Map<String, Object>> list = new ArrayList<>();
        list.addAll(equipmentOnlineRateMapper.selectAllFromDailySummaryView());
        list.addAll(equipmentOnlineRateMapper.selectAllFromEquipmentView3());
        return list.stream().map(this::toVo).collect(Collectors.toList());
    }

    @Override
    public List<EquipmentOnlineRateVO> findByDataLevelFromAltViews(String dataLevel) {
        List<Map<String, Object>> list = new ArrayList<>();
        list.addAll(equipmentOnlineRateMapper.selectByDataLevelFromDailySummaryView(dataLevel));
        list.addAll(equipmentOnlineRateMapper.selectByDataLevelFromEquipmentView3(dataLevel));
        return list.stream().map(this::toVo).collect(Collectors.toList());
    }

    @Override
    public List<EquipmentOnlineRateVO> findLatestByFactoryFromAltViews() {
        List<Map<String, Object>> list = new ArrayList<>();
        list.addAll(equipmentOnlineRateMapper.selectLatestByFactoryFromDailySummaryView());
        list.addAll(equipmentOnlineRateMapper.selectLatestByFactoryFromEquipmentView3());
        return list.stream().map(this::toVo).collect(Collectors.toList());
    }

    @Override
    public List<EquipmentOnlineRateVO> findPreviousByFactoryFromAltViews() {
        List<Map<String, Object>> list = new ArrayList<>();
        list.addAll(equipmentOnlineRateMapper.selectPreviousByFactoryFromDailySummaryView());
        list.addAll(equipmentOnlineRateMapper.selectPreviousByFactoryFromEquipmentView3());
        return list.stream().map(this::toVo).collect(Collectors.toList());
    }

    private EquipmentOnlineRateVO toVo(Map<String, Object> map) {
        return new EquipmentOnlineRateVO(OracleMapConverter.toSerializable(map));
    }
}
