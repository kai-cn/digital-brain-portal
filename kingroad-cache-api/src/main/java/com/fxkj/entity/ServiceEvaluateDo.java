package com.fxkj.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties({ "serviceAreaCode" })
public class ServiceEvaluateDo {
    private String serviceAreaCode;
    private String satisfaction;
    private String complainHandle;
    private int environment;
    private int facilities;
    private int service;
    private int manage;
    private int food;
    private int park;
    private int other;
}
