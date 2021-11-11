package com.kingroad.brainui.utils;

import org.springframework.cglib.core.DebuggingClassWriter;
import org.springframework.cglib.proxy.Enhancer;
import org.springframework.cglib.proxy.MethodInterceptor;
import org.springframework.cglib.proxy.MethodProxy;
import shz.AccessibleHelp;
import shz.R;
import shz.p.Message;
import shz.p.PRException;
import shz.p.Validator;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.function.Function;

@SuppressWarnings("unchecked")
public final class CglibProxy<T> implements MethodInterceptor {
    public static final class CglibProxyInvokeParam {
        Object proxy;
        Object bean;
        Method method;
        Object[] args;
        MethodProxy methodProxy;

        public Object getProxy() {
            return proxy;
        }

        public Object getBean() {
            return bean;
        }

        public Method getMethod() {
            return method;
        }

        public Object[] getArgs() {
            return args;
        }

        public MethodProxy getMethodProxy() {
            return methodProxy;
        }

        CglibProxyInvokeParam(Object proxy, Object bean, Method method, Object[] args, MethodProxy methodProxy) {
            this.proxy = proxy;
            this.bean = bean;
            this.method = method;
            this.args = args;
            this.methodProxy = methodProxy;
        }
    }

    private final T bean;
    private final Function<CglibProxyInvokeParam, ?> executor;

    private CglibProxy(T bean, Function<CglibProxyInvokeParam, ?> executor) {
        this.bean = bean;
        this.executor = executor;
    }

    @Override
    public Object intercept(Object proxy, Method method, Object[] args, MethodProxy methodProxy) {
        if (method.getDeclaringClass() == Object.class) try {
            return method.invoke(bean, args);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            throw PRException.of(e);
        }
        Object invoke = executor.apply(new CglibProxyInvokeParam(proxy, bean, method, args, methodProxy));
        if (method.getReturnType() == void.class) return null;
        Validator.requireNon(invoke == null && method.getReturnType().isPrimitive(), Message.NoSuchMethodException);
        if (invoke == null) return null;
        Validator.requireNon(!AccessibleHelp.canCast(invoke.getClass(), method.getReturnType()), Message.NoSuchMethodException);
        return invoke;
    }

    public static <T> T getProxy(T bean, Function<CglibProxyInvokeParam, ?> executor, String path) {
        Validator.requireNonAnyNull(bean, executor);
        if (R.nonBlank(path)) System.setProperty(DebuggingClassWriter.DEBUG_LOCATION_PROPERTY, path);
        Enhancer enhancer = new Enhancer();
        enhancer.setSuperclass(bean.getClass());
        enhancer.setUseCache(false);
        enhancer.setCallback(new CglibProxy<>(bean, executor));
        return (T) enhancer.create();
    }

    public static <T> T getProxy(T bean, Function<CglibProxyInvokeParam, ?> executor) {
        return getProxy(bean, executor, null);
    }
}