package com.cmbc.dep.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 依赖链一行数据，字段顺序与 SQL 输出列一一对应。
 */
public class DependencyRow {

    @JsonProperty("inst")
    private String inst;

    @JsonProperty("flow")
    private String flow;

    @JsonProperty("task")
    private String task;

    @JsonProperty("sjrq")
    private String sjrq;

    @JsonProperty("status")
    private Integer status;

    @JsonProperty("start")
    private String start;

    @JsonProperty("end")
    private String end;

    @JsonProperty("depInst")
    private String depInst;

    @JsonProperty("depFlow")
    private String depFlow;

    @JsonProperty("depDate")
    private String depDate;

    @JsonProperty("depStatus")
    private Integer depStatus;

    @JsonProperty("depStart")
    private String depStart;

    @JsonProperty("depEnd")
    private String depEnd;

    public String getInst() {
        return inst;
    }

    public void setInst(String inst) {
        this.inst = inst;
    }

    public String getFlow() {
        return flow;
    }

    public void setFlow(String flow) {
        this.flow = flow;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public String getSjrq() {
        return sjrq;
    }

    public void setSjrq(String sjrq) {
        this.sjrq = sjrq;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getStart() {
        return start;
    }

    public void setStart(String start) {
        this.start = start;
    }

    public String getEnd() {
        return end;
    }

    public void setEnd(String end) {
        this.end = end;
    }

    public String getDepInst() {
        return depInst;
    }

    public void setDepInst(String depInst) {
        this.depInst = depInst;
    }

    public String getDepFlow() {
        return depFlow;
    }

    public void setDepFlow(String depFlow) {
        this.depFlow = depFlow;
    }

    public String getDepDate() {
        return depDate;
    }

    public void setDepDate(String depDate) {
        this.depDate = depDate;
    }

    public Integer getDepStatus() {
        return depStatus;
    }

    public void setDepStatus(Integer depStatus) {
        this.depStatus = depStatus;
    }

    public String getDepStart() {
        return depStart;
    }

    public void setDepStart(String depStart) {
        this.depStart = depStart;
    }

    public String getDepEnd() {
        return depEnd;
    }

    public void setDepEnd(String depEnd) {
        this.depEnd = depEnd;
    }
}
