package com.cmbc.dep.controller;

import com.cmbc.dep.dto.DependencyRow;
import com.cmbc.dep.service.DependencyChainService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*", allowedHeaders = "*",
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.OPTIONS}, maxAge = 3600)
public class DependencyChainController {

    private final DependencyChainService dependencyChainService;

    public DependencyChainController(DependencyChainService dependencyChainService) {
        this.dependencyChainService = dependencyChainService;
    }

    @GetMapping("/dependency-chain")
    public List<DependencyRow> dependencyChain(
            @RequestParam(value = "date", required = false)
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date,
            @RequestParam(value = "flow", required = false) String flow,
            @RequestParam(value = "inst", required = false) String inst) {
        return dependencyChainService.queryDependencyChain(date, flow, inst);
    }
}
