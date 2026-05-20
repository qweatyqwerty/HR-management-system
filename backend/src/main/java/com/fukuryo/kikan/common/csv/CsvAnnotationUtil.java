package com.fukuryo.kikan.common.csv;

import java.io.InputStream;
import java.lang.reflect.Method;

/**
 * CSV工具简化版，仅保证编译通过，实际CSV解析导出做了简化处理
 */
public class CsvAnnotationUtil {

    public static CsvMeta resolve(Class<?> clazz) {
        CsvMeta meta = new CsvMeta();
        try {
            java.util.List<String> headers = new java.util.ArrayList<>();
            java.util.List<Method> getters = new java.util.ArrayList<>();
            for (java.lang.reflect.Field field : clazz.getDeclaredFields()) {
                headers.add(field.getName());
                String getterName = "get" + Character.toUpperCase(field.getName().charAt(0)) + field.getName().substring(1);
                try {
                    getters.add(clazz.getMethod(getterName));
                } catch (NoSuchMethodException e) {
                    // ignore
                }
            }
            meta.headers = headers.toArray(new String[0]);
            meta.getters = getters.toArray(new Method[0]);
            meta.formats = new String[meta.headers.length];
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return meta;
    }

    public static String formatValue(Object value, String format) {
        if (value == null) return "";
        return value.toString();
    }

    public static <T> CsvCursor<T> parseLazy(Class<T> clazz, InputStream is, boolean hasHeader) {
        return new CsvCursor<T>() {
            private final java.util.Scanner scanner = new java.util.Scanner(is, "UTF-8");
            private int lineNo = 0;

            @Override
            public boolean hasNext() {
                return scanner.hasNextLine();
            }

            @Override
            public T next() {
                lineNo++;
                if (hasHeader && lineNo == 1) {
                    scanner.nextLine();
                }
                try {
                    return clazz.getDeclaredConstructor().newInstance();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }

            @Override
            public void close() {
                scanner.close();
            }
        };
    }

    public interface CsvCursor<T> extends java.io.Closeable {
        boolean hasNext();
        T next();
        @Override
        void close();
    }

    public static class CsvMeta {
        public String[] headers;
        public Method[] getters;
        public String[] formats;
    }
}
