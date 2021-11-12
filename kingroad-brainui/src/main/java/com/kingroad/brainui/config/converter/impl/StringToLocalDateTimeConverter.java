package com.kingroad.brainui.config.converter.impl;

import org.springframework.core.convert.converter.Converter;
import shz.TimeHelp;

import java.time.LocalDateTime;

/**
 * 字符串转LocalDateTime配置
 *
 * @author Yan2020
 * @type: DateConverterConfig
 * @date：2020年11月16日
 */
public class StringToLocalDateTimeConverter implements Converter<String, LocalDateTime> {

    @Override
    public LocalDateTime convert(String s) {
        return TimeHelp.toLdt(s);
    }
}
