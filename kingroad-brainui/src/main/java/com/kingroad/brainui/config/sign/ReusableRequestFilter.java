package com.kingroad.brainui.config.sign;

import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

/**
 * 包装HttpServletRequest 重写获取流方法以支持可重复读
 */
final class ReusableRequestFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        if(req.getRequestURI().startsWith("/sso")) {
            chain.doFilter(request, response);
        }
        ServletRequest requestWrapper = null;
        if (request instanceof HttpServletRequest) {
            HttpServletRequest httpServletRequest = (HttpServletRequest)request;
            String method = httpServletRequest.getMethod();
            String contentType = httpServletRequest.getContentType()==null?"":httpServletRequest.getContentType();
            //如果是POST请求并且不是文件上传
            if(HttpMethod.POST.name().equals(method)&&!contentType.contains(MediaType.MULTIPART_FORM_DATA_VALUE)){
                //重新生成ServletRequest  这个新的ServletRequest 获取流时会将流的数据重写进流里面
                requestWrapper = new RequestReaderHttpServletRequestWrapper((HttpServletRequest) request);
            }

        }
        if (requestWrapper == null) {
            chain.doFilter(request, response);
        } else {
            chain.doFilter(requestWrapper, response);
        }
    }
}
