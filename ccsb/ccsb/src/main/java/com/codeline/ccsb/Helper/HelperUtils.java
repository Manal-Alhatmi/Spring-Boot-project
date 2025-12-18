package com.codeline.ccsb.Helper;

import java.util.List;

public class HelperUtils {
    public static  <T> boolean isNull(T str) {
        return null == str;
    }

    public static <T> boolean isNotNull(T str) {
        return !isNull(str);
    }

    public static <T>  boolean isNull(List<T> List) {
        return List == null;
    }

    public static <T>  boolean isNotNull(List<T> List) {
        return !isNull(List);
    }

    public static <T>  boolean isListEmpty(List<T> List) {
        return List.isEmpty();
    }

    public static <T>  boolean isListNotEmpty(List<T> List) {
        return !isListEmpty(List);
    }
}
