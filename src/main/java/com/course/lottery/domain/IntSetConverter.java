package com.course.lottery.domain;

import java.util.*;
import java.util.stream.Collectors;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class IntSetConverter implements AttributeConverter<Set<Integer>, String> {
    @Override
    public String convertToDatabaseColumn(Set<Integer> attribute) {
        if (attribute == null || attribute.isEmpty()) return null;
        return attribute.stream()
        .sorted()
        .map(String::valueOf)
        .collect(Collectors.joining(","));
    }

    @Override
    public Set<Integer> convertToEntityAttribute(String dbData) {
        if ( dbData == null || dbData.isBlank()) return new LinkedHashSet<>();
        String[] parts = dbData.split(",");
        Set<Integer> result = new LinkedHashSet<>();
        for (String p : parts) {
            String s = p.trim();
            if (!s.isEmpty()) result.add(Integer.parseInt(s));
        }
        return result;
    }
}
