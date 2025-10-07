package com.coffeecart.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtil {
    
    private static Logger logger;
    
    public static Logger getLogger(Class<?> clazz) {
        logger = LogManager.getLogger(clazz);
        return logger;
    }
    
    public static void info(Class<?> clazz, String message) {
        getLogger(clazz).info(message);
    }
    
    public static void warn(Class<?> clazz, String message) {
        getLogger(clazz).warn(message);
    }
    
    public static void error(Class<?> clazz, String message) {
        getLogger(clazz).error(message);
    }
    
    public static void error(Class<?> clazz, String message, Throwable throwable) {
        getLogger(clazz).error(message, throwable);
    }
    
    public static void debug(Class<?> clazz, String message) {
        getLogger(clazz).debug(message);
    }
}