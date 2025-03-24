package com.kingroad.brainui.utils;

import cn.hutool.core.util.StrUtil;
import com.kingroad.brainui.enums.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * VideoUrlChangeUtil Description
 *
 * @author Alec
 * @date 2023-08-02 10:46
 */
@Slf4j
@Component
public class VideoUrlChangeUtil {

    @Value("${https.used}")
    private Boolean httpsUsed;

    public String changeUrl(String url) {
        if(StrUtil.isNotBlank(url) && (null != httpsUsed && httpsUsed))
        {
            String[] split = url.split("/");
            if(split.length > 2)
            {
                VideoChangeEnum enumByOriginal = VideoChangeEnum.getEnumByOriginal(split[2]);
                if(null != enumByOriginal)
                {
                    url = url.replace(enumByOriginal.getOriginalUrl(), enumByOriginal.getChangeUrl());
                }
            }
        }
        return url;
    }

    public String changeUrlKa(String url) {
        if(StrUtil.isNotBlank(url) && (null != httpsUsed && httpsUsed))
        {
            String[] split = url.split("/");
            if(split.length > 2)
            {
                KaChangeEnum enumByOriginal = KaChangeEnum.getEnumByOriginal(split[2]);
                if(null != enumByOriginal)
                {
                    url = url.replace(enumByOriginal.getOriginalUrl(), enumByOriginal.getChangeUrl());
                }
            }
        }
        return url;
    }

    public String changeUrlTun(String url) {
        if(StrUtil.isNotBlank(url) && (null != httpsUsed && httpsUsed))
        {
            String[] split = url.split("/");
            if(split.length > 2)
            {
                TunChangeEnum enumByOriginal = TunChangeEnum.getEnumByOriginal(split[2]);
                if(null != enumByOriginal)
                {
                    url = url.replace(enumByOriginal.getOriginalUrl(), enumByOriginal.getChangeUrl());
                }
            }
        }
        return url;
    }

    public String changeUrlAi(String url) {
        if(StrUtil.isNotBlank(url))
        {
            String[] split = url.split("/");
            if(split.length > 2)
            {
                if((null != httpsUsed && httpsUsed))
                {
                    AiUrlhttpsChangeEnum enumByOriginal = AiUrlhttpsChangeEnum.getEnumByOriginal(split[2]);
                    if(null != enumByOriginal)
                    {
                        url = url.replace(enumByOriginal.getOriginalUrl(), enumByOriginal.getChangeUrl());
                    }
                    return url;
                }

                AiUrlChangeEnum enumByOriginal = AiUrlChangeEnum.getEnumByOriginal(split[2]);
                if(null != enumByOriginal)
                {
                    url = url.replace(enumByOriginal.getOriginalUrl(), enumByOriginal.getChangeUrl());
                }
            }
        }
        return url;
    }
}