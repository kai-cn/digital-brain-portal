package com.kingroad.brainui.config.converter;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import shz.TimeHelp;
import com.kingroad.brainui.config.converter.impl.StringToDateConverter;
import com.kingroad.brainui.config.converter.impl.StringToLocalDateTimeConverter;

/**
 * 类型转换配置
 *
 * @author Yan2020
 * @type: DateConverterConfig
 * @date：2020年11月16日
 */
@Configuration
public class ConverterConfig {

    /**
     * 字符串转Date
     */
    @Bean
    public StringToDateConverter stringToDateConverter() {
        return new StringToDateConverter();
    }

    /**
     * 字符串转LocalDateTime
     */
    @Bean
    public StringToLocalDateTimeConverter stringToLocalDateTimeConverter() {
        return new StringToLocalDateTimeConverter();
    }

    /**
     * 自定义json序列化
     */
    @Bean
    public Jackson2ObjectMapperBuilderCustomizer jackson2ObjectMapperBuilderCustomizer(
            StringToDateConverter stringToDateConverter,
            StringToLocalDateTimeConverter stringToLocalDateTimeConverter
    ) {
        return builder -> builder
                //自定义反序列化配置
                .deserializerByType(Date.class, new JsonDeserializer<Date>() {
                    @Override
                    public Date deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
                        return stringToDateConverter.convert(p.getText());
                    }
                })
                .deserializerByType(LocalDateTime.class, new JsonDeserializer<LocalDateTime>() {
                    @Override
                    public LocalDateTime deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
                        return stringToLocalDateTimeConverter.convert(p.getText());
                    }
                })
                //自定义序列化配置
                .serializerByType(LocalDateTime.class, new LocalDateTimeSerializer(TimeHelp.DATE_TIME_PATTERN))
                .serializerByType(LocalDate.class, new LocalDateSerializer(TimeHelp.DATE_PATTERN));
    }
}
