package com.kingroad.brainui.config.sign;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Map;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ReadListener;
import javax.servlet.ServletException;
import javax.servlet.ServletInputStream;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;

import org.springframework.web.util.ContentCachingRequestWrapper;

import shz.IOHelp;
import shz.R;
import shz.ToMap;
import shz.p.PRException;
import shz.p.Validator;

/**
 * 包装HttpServletRequest 重写获取流方法以支持可重复读
 */
final class ReusableRequestFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
    	HttpServletRequest req = (HttpServletRequest) servletRequest;
    	if(req.getRequestURI().startsWith("/sso")) {
    		filterChain.doFilter(servletRequest, servletResponse);
    	} else {
    		filterChain.doFilter(new ReusableRequestWrapper(req), servletResponse);
    	}
    }

    public static class ReusableRequestWrapper extends ContentCachingRequestWrapper {
        private final Charset charset;
        private final byte[] body;
        private Map<String, String[]> parameterMap;

        public ReusableRequestWrapper(HttpServletRequest request) {
            super(request);
            charset = Charset.forName(request.getCharacterEncoding());
            try {
                body = new String(IOHelp.read(request.getInputStream()), charset).getBytes(charset);
            } catch (IOException e) {
                throw PRException.of(e);
            }
            Map<String, String[]> parameterMap = request.getParameterMap();
            if (Validator.nonEmpty(parameterMap)) {
                this.parameterMap = ToMap.get(parameterMap.size()).build();
                this.parameterMap.putAll(parameterMap);
            }
        }

        public ReusableRequestWrapper(HttpServletRequest request, Map<String, Object> extraParams) {
            this(request);
            if (Validator.nonEmpty(extraParams)) {
                parameterMap = ToMap.get((Validator.nonEmpty(parameterMap) ? parameterMap.size() : 0) + extraParams.size()).build();
                extraParams.forEach(this::addParameter);
            }
        }

        private void addParameter(String name, Object value) {
            if (value != null) {
                if (value instanceof String[]) parameterMap.put(name, (String[]) value);
                else if (value instanceof String) parameterMap.put(name, new String[]{(String) value});
                else parameterMap.put(name, new String[]{String.valueOf(value)});
            }
        }

        @Override
        public final ServletInputStream getInputStream() {
            return new ReusableServletInputStream(body);
        }

        public static final class ReusableServletInputStream extends ServletInputStream {
            private final ByteArrayInputStream bais;

            ReusableServletInputStream(byte[] body) {
                bais = new ByteArrayInputStream(body);
            }

            @Override
            public boolean isFinished() {
                return false;
            }

            @Override
            public boolean isReady() {
                return false;
            }

            @Override
            public void setReadListener(ReadListener readListener) {
            }

            @Override
            public int read() {
                return bais.read();
            }
        }

        @Override
        public final BufferedReader getReader() {
            return IOHelp.getBr(getInputStream(), charset);
        }

        @Override
        public final String getParameter(String name) {
            if (R.isEmpty(parameterMap)) return null;
            String[] values = parameterMap.get(name);
            if (R.isEmpty(values)) return null;
            return values[0];
        }

        @Override
        public final String[] getParameterValues(String name) {
            if (R.isEmpty(parameterMap)) return R.emptyArray();
            String[] values = parameterMap.get(name);
            if (R.isEmpty(values)) return R.emptyArray();
            return values;
        }
    }
}
