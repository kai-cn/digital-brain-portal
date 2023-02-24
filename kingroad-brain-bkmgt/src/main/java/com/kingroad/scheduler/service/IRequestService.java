package com.kingroad.scheduler.service;

import java.util.Map;

public interface IRequestService {

    Map<String, Object> getSyncMap(String syncTable, String syncNum);

    Map<String, String> getTokenMap();
}
