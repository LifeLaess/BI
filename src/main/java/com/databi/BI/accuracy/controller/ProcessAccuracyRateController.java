package com.databi.BI.accuracy.controller;

import com.databi.BI.accuracy.service.ProcessAccuracyRateService;
import com.databi.BI.accuracy.vo.ProcessAccuracyRateVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 追溯准确率 REST API 控制器
 * 视图：PROCESS_THROUGHPUT_VIEW2，主字段：AVG_ACCURACY_RATE
 * dataLevel: WEEKLY-周, MONTHLY-月, YEARLY-年
 */
@Slf4j
@RestController
@RequestMapping("/api/process-accuracy-rate")
public class ProcessAccuracyRateController {

    private final ProcessAccuracyRateService processAccuracyRateService;

    public ProcessAccuracyRateController(ProcessAccuracyRateService processAccuracyRateService) {
        this.processAccuracyRateService = processAccuracyRateService;
    }

    /**
     * 查询列表，支持按 dataLevel 过滤
     */
    @GetMapping
    public List<ProcessAccuracyRateVO> list(
            @RequestParam(required = false) String dataLevel) {
        log.info("GET /api/process-accuracy-rate dataLevel={}", dataLevel);
        List<ProcessAccuracyRateVO> result;
        if (dataLevel == null || dataLevel.trim().isEmpty()) {
            result = processAccuracyRateService.findAll();
        } else {
            result = processAccuracyRateService.findByDataLevel(dataLevel.trim().toUpperCase());
        }
        log.info("GET /api/process-accuracy-rate 返回 {} 条", result.size());
        return result;
    }

    /**
     * 按工厂汇总：每个工厂取最新一周、一月、一年的汇总
     */
    @GetMapping("/by-factory")
    public List<ProcessAccuracyRateVO> listByFactory() {
        log.info("GET /api/process-accuracy-rate/by-factory");
        List<ProcessAccuracyRateVO> result = processAccuracyRateService.findLatestByFactory();
        log.info("GET /api/process-accuracy-rate/by-factory 返回 {} 条", result.size());
        return result;
    }
}
