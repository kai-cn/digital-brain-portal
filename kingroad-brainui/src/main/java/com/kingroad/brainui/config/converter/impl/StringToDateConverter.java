package com.kingroad.brainui.config.converter.impl;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.core.convert.converter.Converter;
import com.kingroad.brainui.exception.BusinessException;

import java.text.ParseException;
import java.util.Date;

/**
 * 字符串转Date配置
 *
 * @author Yan2020
 * @type: DateConverterConfig
 * @date：2020年11月16日
 */
public class StringToDateConverter implements Converter<String, Date> {

    @Override
    public Date convert(String s) {
        try {
            return StringUtils.isBlank(s) ? null : DateUtils.parseDate(s, SUPPORT_DATE_FORMATS);
        } catch (ParseException e) {
            throw new BusinessException("时间格式解析失败!", e);
        }
    }

    private static final String[] SUPPORT_DATE_FORMATS = {"yyyy-MM-dd", "yyyy-MM-dd HH:mm", "yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd+HH:mm:ss"};

}
