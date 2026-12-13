package com.distribution.dtos;

import com.distribution.models.ColumnReport;

import java.util.List;

public record ReportHallsDto(List<HallDto> sourceList, List<ColumnReport> columnsReport) {
}
