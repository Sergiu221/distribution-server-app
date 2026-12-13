package com.distribution.dtos;

import com.distribution.models.ColumnReport;

import java.util.List;

public record ReportCandidatesDto(List<CandidateDto> sourceList, List<ColumnReport> columnsReport) {
}
