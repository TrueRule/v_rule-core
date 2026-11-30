package com.vgbhfive.v_rule.core.common.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.validation.constraints.NotNull;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ClazzUtil {

    private static final Logger logger = LoggerFactory.getLogger(ClazzUtil.class);

    /**
     * 根据属性名构造对应的get方法获取该对象对应的值
     *
     * @param name
     * @param object
     * @return
     */
    public static Object getFieldValueByName(String name, Object object) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        String fieldname = name.substring(0, 1).toUpperCase();
        String getter = "get" + fieldname + name.substring(1);
        Method method = object.getClass().getMethod(getter, new Class[]{});
        method.setAccessible(true);
        Object value = method.invoke(object);
        return value;
    }

    /**
     * 根据属性名获取该对象对应的值
     *
     * @param name
     * @param object
     * @return
     */
    public static Object getDeclaredFieldByName(String name, Object object) throws NoSuchFieldException, IllegalAccessException {
        Field field = object.getClass().getDeclaredField(name);
        return field.get(object);
    }

    /**
     * 根据属性名构造对应的set方法设置该对象对应的值
     *
     * @param name
     * @param values
     * @param object
     * @param types  选择使用正确的参数类型
     * @return
     */
    public static void setFieldValueByName(String name, Object[] values, @NotNull Object object, Class<?>... types) throws NoSuchFieldException, IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        String fieldname = name.substring(0, 1).toUpperCase();
        String setter = "set" + fieldname + name.substring(1);
        Method method = object.getClass().getMethod(setter, types);
        method.setAccessible(true);
        method.invoke(object, values);
    }

    /**
     * 根据属性名谁知该对象对应的值
     *
     * @param name
     * @param object
     * @return
     */
    public static void setDeclaredFieldByName(String name, Object object, Object value) throws NoSuchFieldException, IllegalAccessException {
        Field field = object.getClass().getDeclaredField(name);
        field.set(object, value);
    }

    /**
     * 获取反射调用某个类的方法
     * @param obj 实体类
     * @param methodName 方法名（该方法中不要重载任何函数接口，否则可能会因为参数的长度导致调用不同的方法）
     * @return
     * @throws InvocationTargetException
     * @throws IllegalAccessException
     */
    public static Method getInvokeMethod(Object obj, String methodName) {
        Class clazz = obj.getClass();
        Method[] m = clazz.getDeclaredMethods();
        for (Method method : m) {
            if (methodName.equals(method.getName())) {
                method.setAccessible(true);
                return method;
            }
        }
        return null;
    }

    /**
     * 反射调用某个类的方法
     * @param obj 实体类
     * @param method 方法名（该方法中不要重载任何函数接口，否则可能会因为参数的长度导致调用不同的方法）
     * @param args 参数集合
     * @return
     * @throws InvocationTargetException
     * @throws IllegalAccessException
     */
    public static Object invokeMethod(Object obj, Method method, Object... args)
            throws InvocationTargetException, IllegalAccessException, InstantiationException {
        Class clazz = obj.getClass();
        logger.debug(String.format("Invoke Clazz: %s Method: %s Params: %s", clazz.getName(), method.getName(), args.length));
        return method.invoke(clazz.newInstance(), args);
    }

    /**
     * 检查函数方法的入参长度是否正确
     * @param method 方法名（该方法中不要重载任何函数接口，否则可能会因为参数的长度导致调用不同的方法）
     * @param args 参数集合
     * @return
     * @throws InvocationTargetException
     * @throws IllegalAccessException
     */
    public static boolean checkMethodArgsLength(Method method, Object... args) {
        if (args.length != method.getParameterCount()) {
            logger.debug("args: %s - classes: %s",args.length, method.getParameterCount());
            return false;
        }
        return true;
    }

    /**
     * 检查函数方法的入参类型是否正确
     * @param method 方法名（该方法中不要重载任何函数接口，否则可能会因为参数的长度导致调用不同的方法）
     * @param args 参数集合
     * @return
     * @throws InvocationTargetException
     * @throws IllegalAccessException
     */
    public static boolean checkMethodArgsType(Method method, Object... args) {
        Class[] classes = method.getParameterTypes();
        for (int i = 0; i < classes.length; i++) {
            logger.debug("args: %s - classes: %s", args[i].getClass(), classes[i]);
            if (args[i].getClass() != classes[i]) {
                return false;
            }
        }
        return true;
    }

}
