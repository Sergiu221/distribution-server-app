package com.distribution.builders;

import com.distribution.dtos.GradesDto;

import java.util.List;

public class GradesBuilder {
    public static GradesDto buildDTO(List<String> fields) {
        return new GradesDto(Long.valueOf(fields.get(0)), null, Double.valueOf(fields.get(1)), fields.get(2),
                Double.valueOf(fields.get(3)), fields.get(4));
    }
}
