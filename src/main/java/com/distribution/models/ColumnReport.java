package com.distribution.models;

import lombok.Data;

import java.io.Serializable;

@Data
public class ColumnReport implements Serializable {
    private String field;
    private String text;
    private String dataType;
    private boolean isReport;
}
