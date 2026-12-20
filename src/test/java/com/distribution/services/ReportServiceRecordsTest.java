package com.distribution.services;

import com.distribution.dtos.CandidateDto;
import com.distribution.dtos.HallDto;
import com.distribution.dtos.ReportCandidatesDto;
import com.distribution.dtos.ReportHallsDto;
import com.distribution.models.ColumnReport;
import com.distribution.utils.StatusExam;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The table downloads send record DTOs to Jasper. Jasper's bean data source
 * looks for JavaBeans getters (getCnp()), which records don't have (cnp()).
 */
class ReportServiceRecordsTest {
    private final ReportService reportService = new ReportService();
    private File generated;

    @AfterEach
    void deleteGeneratedFile() {
        if (generated != null) {
            generated.delete();
        }
    }

    @Test
    void generatesCandidatesPdfFromRecords() throws IOException {
        CandidateDto candidate = new CandidateDto(1930120001L, "Ion", "Popescu", "Informatica RO", "Racovita", 9.5, 9.8,
                "C309", 1, StatusExam.ADMIS);
        ReportCandidatesDto request = new ReportCandidatesDto(List.of(candidate),
                List.of(column("cnp", "CNP", "java.lang.Long"), column("lastName", "Nume", "java.lang.String"),
                        column("bacGrade", "Bac", "java.lang.Double")));
        generated = reportService.generateReportCandidates(request);
        assertIsPdf(generated);
    }

    @Test
    void generatesHallsPdfFromRecords() throws IOException {
        HallDto hall = new HallDto(1, "C309", 24, 24, List.of());
        ReportHallsDto request = new ReportHallsDto(List.of(hall),
                List.of(column("name", "Nume", "java.lang.String"), column("size", "Locuri", "java.lang.Integer")));
        generated = reportService.generateReportHalls(request);
        assertIsPdf(generated);
    }

    private static ColumnReport column(String field, String text, String dataType) {
        ColumnReport column = new ColumnReport();
        column.setField(field);
        column.setText(text);
        column.setDataType(dataType);
        column.setReport(true);
        return column;
    }

    private static void assertIsPdf(File file) throws IOException {
        assertThat(file).isNotNull().exists();
        byte[] header = new byte[4];
        try (var in = Files.newInputStream(file.toPath())) {
            assertThat(in.read(header)).isEqualTo(4);
        }
        assertThat(new String(header)).isEqualTo("%PDF");
    }
}
