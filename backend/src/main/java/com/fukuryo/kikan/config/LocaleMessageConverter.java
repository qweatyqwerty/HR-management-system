package com.fukuryo.kikan.config;

import org.springframework.stereotype.Component;

@Component
public class LocaleMessageConverter {
    public String convert(String key, Object... args) {
        // 简化实现：直接拼接参数返回
        StringBuilder sb = new StringBuilder(key);
        if (args != null && args.length > 0) {
            sb.append(": ");
            for (int i = 0; i < args.length; i++) {
                if (i > 0) sb.append(", ");
                sb.append(args[i]);
            }
        }
        return sb.toString();
    }
}
