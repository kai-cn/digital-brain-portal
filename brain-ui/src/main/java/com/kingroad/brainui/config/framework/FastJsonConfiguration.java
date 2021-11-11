/**
 * Copyright 2016-2030 this code originate from mgicode framework, using it under the below License
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.kingroad.brainui.config.framework;
//
//import com.alibaba.fastjson.serializer.SerializerFeature;
//import com.alibaba.fastjson.support.config.FastJsonConfig;
//import com.alibaba.fastjson.support.spring.FastJsonHttpMessageConverter;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.MediaType;
//import org.springframework.http.converter.HttpMessageConverter;
//import org.springframework.http.converter.StringHttpMessageConverter;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
//import java.nio.charset.Charset;
//import java.util.ArrayList;
//import java.util.List;
//
//
//@Configuration
//public class FastJsonConfiguration implements WebMvcConfigurer {
//
//    FastJsonHttpMessageConverter fastJsonHttpMessageConverter() {
//        FastJsonHttpMessageConverter fastJsonHttpMessageConverter = new FastJsonHttpMessageConverter();
//        FastJsonConfig fastJsonConfig = new FastJsonConfig();
//        fastJsonConfig.setSerializerFeatures(
//                SerializerFeature.QuoteFieldNames,
//                SerializerFeature.WriteMapNullValue,
//                SerializerFeature.DisableCircularReferenceDetect,
//                SerializerFeature.WriteDateUseDateFormat,
//                // SerializerFeature.PrettyFormat,
//                SerializerFeature.WriteNullStringAsEmpty);
//        fastJsonConfig.setCharset(Charset.forName("UTF-8"));
//        List<MediaType> mediaTypeList = new ArrayList<>();
//        mediaTypeList.add(MediaType.APPLICATION_JSON_UTF8);
//        mediaTypeList.add(MediaType.APPLICATION_JSON);
//        fastJsonHttpMessageConverter.setSupportedMediaTypes(mediaTypeList);
//        fastJsonHttpMessageConverter.setFastJsonConfig(fastJsonConfig);
//        return fastJsonHttpMessageConverter;
//    }
//
//
//    //保证StringHttpMessageConverter在FastJsonHttpMessageConverter前被调用
//    @Override
//    public void extendMessageConverters(List<HttpMessageConverter<?>> converters) {
//        //converters.removeIf(t -> t instanceof MappingJackson2HttpMessageConverter);
//        converters.clear();
//        StringHttpMessageConverter converter = new StringHttpMessageConverter(Charset.forName("UTF-8"));
//        converters.add(converter);
//        converters.add(fastJsonHttpMessageConverter());
//    }
//
//
////    @Bean
////    public MyMessageConverter converter() {
////        return new MyMessageConverter();
////    }
//
//
////    @Override
////    public void extendMessageConverters(List<HttpMessageConverter<?>> converters) {
////        FastJsonHttpMessageConverter fjc = new FastJsonHttpMessageConverter();
////        FastJsonConfig fj = new FastJsonConfig();
////        //    　fastJson配置实体调用setSerializerFeatures方法可以配置多个过滤方式，常用的如下：
//////　　1、WriteNullListAsEmpty  ：List字段如果为null,输出为[],而非null
//////　　2、WriteNullStringAsEmpty ： 字符类型字段如果为null,输出为"",而非null
//////　　3、DisableCircularReferenceDetect ：消除对同一对象循环引用的问题，默认为false（如果不配置有可能会进入死循环）
//////　　4、WriteNullBooleanAsFalse：Boolean字段如果为null,输出为false,而非null
//////　　5、WriteMapNullValue：是否输出值为null的字段,默认为false。
////        fj.setSerializerFeatures(SerializerFeature.DisableCircularReferenceDetect);
////        fjc.setFastJsonConfig(fj);
////        converters.add(fjc);
////    }
////@Bean
////public HttpMessageConverters customConverters() {
////    FastJsonConfig fastJsonConfig = new FastJsonConfig();
////    fastJsonConfig.setSerializerFeatures(SerializerFeature.QuoteFieldNames, SerializerFeature.WriteDateUseDateFormat, SerializerFeature.WriteNonStringValueAsString);
////
////    FastJsonHttpMessageConverter fastJson = new FastJsonHttpMessageConverter();
////    fastJson.setFastJsonConfig(fastJsonConfig);
////    List<MediaType> mediaTypeList = new ArrayList<>();
////    mediaTypeList.add(MediaType.valueOf("application/json;charset=UTF-8"));
////    mediaTypeList.add(MediaType.valueOf("text/html;charset=UTF-8"));
////    fastJson.setSupportedMediaTypes(mediaTypeList);
////    return new HttpMessageConverters(fastJson);
////}
//}