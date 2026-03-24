package com.databi.BI.equipment.controller;

import com.databi.BI.equipment.service.EquipmentOnlineRateService;
import com.databi.BI.equipment.vo.EquipmentOnlineRateVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 设备在线率 REST API 控制器（新增视图版本）
 * 数据来源：EQUIPMENT_DAILY_SUMMARY_VIEW, EQUIPMENT_VIEW3
 * dataLevel: WEEKLY-周, MONTHLY-月, YEARLY-年
 */
@Slf4j
@RestController
@RequestMapping("/api/equipment-online-rate-alt")
public class EquipmentOnlineRateAltController {

    private final EquipmentOnlineRateService equipmentOnlineRateService;

    public EquipmentOnlineRateAltController(EquipmentOnlineRateService equipmentOnlineRateService) {
        this.equipmentOnlineRateService = equipmentOnlineRateService;
    }

    /**
     * 查询列表，支持按 dataLevel 过滤
     */
    @GetMapping
    public List<EquipmentOnlineRateVO> list(
            @RequestParam(required = false) String dataLevel) {
        log.info("GET /api/equipment-online-rate-alt dataLevel={}", dataLevel);
        List<EquipmentOnlineRateVO> result;
        if (dataLevel == null || dataLevel.trim().isEmpty()) {
            result = equipmentOnlineRateService.findAllFromAltViews();
        } else {
            result = equipmentOnlineRateService.findByDataLevelFromAltViews(dataLevel.trim().toUpperCase());
        }
        log.info("GET /api/equipment-online-rate-alt 返回 {} 条", result.size());
        return result;
    }

    /**
     * 按工厂汇总：每个工厂取最新一周、一月、一年的汇总
     */
    @GetMapping("/by-factory")
    public List<EquipmentOnlineRateVO> listByFactory() {
        log.info("GET /api/equipment-online-rate-alt/by-factory");
        List<EquipmentOnlineRateVO> result = equipmentOnlineRateService.findLatestByFactoryFromAltViews();
        log.info("GET /api/equipment-online-rate-alt/by-factory 返回 {} 条", result.size());
        return result;
    }

    /**
     * 上周/上月/上年，用于环比比较
     */
    @GetMapping("/by-factory/previous")
    public List<EquipmentOnlineRateVO> listPreviousByFactory() {
        log.info("GET /api/equipment-online-rate-alt/by-factory/previous");
        List<EquipmentOnlineRateVO> result = equipmentOnlineRateService.findPreviousByFactoryFromAltViews();
        log.info("GET /api/equipment-online-rate-alt/by-factory/previous 返回 {} 条", result.size());
        return result;
    }
}
