package com.databi.BI.common;

import java.util.HashMap;
import java.util.Map;

/**
 * 将 Oracle/JDBC 返回的 Map 中不可序列化类型转为 Jackson 可序列化的类型
 * 解决 oracle.sql.TIMESTAMP、oracle.sql.TIMESTAMPTZ、java.sql.Timestamp 等导致的 JSON 序列化异常
 */
public final class OracleMapConverter {

    private OracleMapConverter() {
    }

    public static Map<String, Object> toSerializable(Map<String, Object> source) {
        if (source == null) {
            return null;
        }
        Map<String, Object> result = new HashMap<String, Object>(source.size());
        for (Map.Entry<String, Object> entry : source.entrySet()) {
            result.put(entry.getKey(), toSerializableValue(entry.getValue()));
        }
        return result;
    }

    private static Object toSerializableValue(Object value) {
        if (value == null) {
            return null;
        }
        String className = value.getClass().getName();
        // oracle.sql.TIMESTAMP / oracle.sql.TIMESTAMPTZ / oracle.sql.DATE
        if (className.startsWith("oracle.sql.")) {
            Object converted = convertOracleSqlType(value);
            if (converted != null) {
                return converted;
            }
            // 转换失败时返回空字符串，避免 oracle.sql.XXX@hash 等不可序列化输出
            return "";
        }
        // java.sql.Timestamp / Date / Time
        if (value instanceof java.sql.Timestamp) {
            return ((java.sql.Timestamp) value).toString();
        }
        if (value instanceof java.sql.Date) {
            return ((java.sql.Date) value).toString();
        }
        if (value instanceof java.sql.Time) {
            return ((java.sql.Time) value).toString();
        }
        if (value instanceof java.util.Date) {
            return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format((java.util.Date) value);
        }
        return value;
    }

    /**
     * 转换 oracle.sql.* 类型为可序列化的 String
     */
    private static Object convertOracleSqlType(Object value) {
        Class<?> clazz = value.getClass();
        // 尝试 timestampValue() - TIMESTAMP, DATE
        try {
            java.lang.reflect.Method m = clazz.getMethod("timestampValue");
            Object ts = m.invoke(value);
            return ts != null ? ts.toString() : null;
        } catch (Exception ignored) {
        }
        // 尝试 timestampValue(Connection) - TIMESTAMPTZ 等需要连接的类型，传 null 部分驱动可接受
        try {
            java.lang.reflect.Method m = clazz.getMethod("timestampValue", java.sql.Connection.class);
            Object ts = m.invoke(value, (Object) null);
            return ts != null ? ts.toString() : null;
        } catch (Exception ignored) {
        }
        // 尝试 toJdbcTimestamp(Connection)
        try {
            java.lang.reflect.Method m = clazz.getMethod("toJdbcTimestamp", java.sql.Connection.class);
            Object ts = m.invoke(value, (Object) null);
            return ts != null ? ts.toString() : null;
        } catch (Exception ignored) {
        }
        // 尝试 stringValue() - 无参版本
        try {
            java.lang.reflect.Method m = clazz.getMethod("stringValue");
            return m.invoke(value);
        } catch (Exception ignored) {
        }
        // 尝试 toTimestamp()
        try {
            java.lang.reflect.Method m = clazz.getMethod("toTimestamp");
            Object ts = m.invoke(value);
            return ts != null ? ts.toString() : null;
        } catch (Exception ignored) {
        }
        return null;
    }
}
