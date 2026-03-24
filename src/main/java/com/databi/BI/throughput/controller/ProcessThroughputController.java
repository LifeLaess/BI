package com.databi.BI.throughput.controller;

import com.databi.BI.throughput.service.ProcessThroughputService;
import com.databi.BI.throughput.vo.ProcessThroughputVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 追溯直通率 REST API 控制器
 * 视图：PROCESS_THROUGHPUT_VIEW
 * dataLevel: WEEKLY-周, MONTHLY-月, YEARLY-年
 */
@Slf4j
@RestController
@RequestMapping("/api/process-throughput")
public class ProcessThroughputController {

    private final ProcessThroughputService processThroughputService;

    public ProcessThroughputController(ProcessThroughputService processThroughputService) {
        this.processThroughputService = processThroughputService;
    }

    /**
     * 查询列表，支持按 dataLevel 过滤
     */
    @GetMapping
    public List<ProcessThroughputVO> list(
            @RequestParam(required = false) String dataLevel) {
        log.info("GET /api/process-throughput dataLevel={}", dataLevel);
        List<ProcessThroughputVO> result;
        if (dataLevel == null || dataLevel.trim().isEmpty()) {
            result = processThroughputService.findAll();
        } else {
            result = processThroughputService.findByDataLevel(dataLevel.trim().toUpperCase());
        }
        log.info("GET /api/process-throughput 返回 {} 条", result.size());
        return result;
    }

    /**
     * 按工厂汇总：每个工厂取最新一周、一月、一年的汇总
     */
    @GetMapping("/by-factory")
    public List<ProcessThroughputVO> listByFactory() {
        log.info("GET /api/process-throughput/by-factory");
        List<ProcessThroughputVO> result = processThroughputService.findLatestByFactory();
        log.info("GET /api/process-throughput/by-factory 返回 {} 条", result.size());
        return result;
    }
}
