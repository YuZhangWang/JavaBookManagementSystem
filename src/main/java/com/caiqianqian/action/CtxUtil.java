/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:36:16
 * @link: https://yuzhang.wang/
 */

package com.caiqianqian.action;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

/**
 * Spring容器上下文工具类，用于获取当前的Spring容器
 * 实现了接口ApplicationContextAware且该类被Spring管理
 * 则会自动调用setApplicationContext方法获取Spring容器对象
 */
@Component public class CtxUtil implements ApplicationContextAware
{
    public static ApplicationContext ctx;

    /**
     * @param clazz
     * @param <T>
     * @return 根据类型获得bean
     */
    public static <T> T getBean(Class<T> Clazz)
    {
        return ctx.getBean(Clazz);
    }

    /**
     * @param name
     * @return 根据名称获得bean
     */
    public static Object getBean(String Name)
    {
        return ctx.getBean(Name);
    }

    @Override public void setApplicationContext(ApplicationContext ApplicationContextValue) throws BeansException
    {
        ctx = ApplicationContextValue;
    }
}
