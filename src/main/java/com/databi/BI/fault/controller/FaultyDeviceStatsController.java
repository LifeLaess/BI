package com.databi.BI.fault.controller;

import com.databi.BI.fault.service.FaultyDeviceStatsService;
import com.databi.BI.fault.vo.FaultyDeviceStatsVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 故障设备统计 REST API 控制器
 * 视图：V_FAULTY_DEVICE_STATS
 * DEVICE_NAME-设备名称, TOTAL_FAULT_COUNT-故障次数, DATA_LEVEL-WEEKLY/MONTHLY/YEARLY
 */
@Slf4j
@RestController
@RequestMapping("/api/faulty-device-stats")
public class FaultyDeviceStatsController {

    private final FaultyDeviceStatsService faultyDeviceStatsService;

    public FaultyDeviceStatsController(FaultyDeviceStatsService faultyDeviceStatsService) {
        this.faultyDeviceStatsService = faultyDeviceStatsService;
    }

    /**
     * 查询列表，支持按 dataLevel 过滤
     */
    @GetMapping
    public List<FaultyDeviceStatsVO> list(
            @RequestParam(required = false) String dataLevel) {
        log.info("GET /api/faulty-device-stats dataLevel={}", dataLevel);
        List<FaultyDeviceStatsVO> result;
        if (dataLevel == null || dataLevel.trim().isEmpty()) {
            result = faultyDeviceStatsService.findAll();
        } else {
            result = faultyDeviceStatsService.findByDataLevel(dataLevel.trim().toUpperCase());
        }
        log.info("GET /api/faulty-device-stats 返回 {} 条", result.size());
        return result;
    }

    /**
     * 最新周/月/年各取故障次数TOP5（全局，无工厂维度）
     */
    @GetMapping("/top5")
    public List<FaultyDeviceStatsVO> top5() {
        log.info("GET /api/faulty-device-stats/top5");
        List<FaultyDeviceStatsVO> result = faultyDeviceStatsService.findTop5ByLatestPeriod();
        log.info("GET /api/faulty-device-stats/top5 返回 {} 条", result.size());
        return result;
    }

    /**
     * 按工厂：每个工厂最新周/月/年各取故障TOP5，返回含 FACTORY_NAME，前端可按工厂筛选（与 rfid-read-rate-summary/by-factory 一致）
     */
    @GetMapping("/top5/by-factory")
    public List<FaultyDeviceStatsVO> top5ByFactory() {
        log.info("GET /api/faulty-device-stats/top5/by-factory");
        List<FaultyDeviceStatsVO> result = faultyDeviceStatsService.findTop5ByLatestPeriodByFactory();
        log.info("GET /api/faulty-device-stats/top5/by-factory 返回 {} 条", result.size());
        return result;
    }
}
