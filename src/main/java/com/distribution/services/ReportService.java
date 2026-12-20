package com.distribution.services;

import ar.com.fdvs.dj.core.DynamicJasperHelper;
import ar.com.fdvs.dj.core.layout.ClassicLayoutManager;
import ar.com.fdvs.dj.domain.DynamicReport;
import ar.com.fdvs.dj.domain.Style;
import ar.com.fdvs.dj.domain.builders.FastReportBuilder;
import ar.com.fdvs.dj.domain.constants.Border;
import ar.com.fdvs.dj.domain.constants.HorizontalTextAlign;
import com.distribution.dtos.ReportCandidatesDto;
import com.distribution.dtos.ReportHallsDto;
import com.distribution.entities.AdmissionResult;
import com.distribution.entities.Candidate;
import com.distribution.models.ColumnReport;
import com.distribution.repositories.AdmissionResultRepository;
import com.distribution.repositories.CandidateRepository;
import com.distribution.utils.AdmissionType;
import com.distribution.utils.FieldWidth;
import com.distribution.utils.ListAllocationType;
import com.distribution.utils.RecordDataSources;
import com.distribution.exceptions.ReportGenerationException;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

@Service
public class ReportService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ReportService.class);
    public static final String CANDIDATES_TITLE = "Candidati";
    public static final String HALLS_TITLE = "Sali";
    public static final String CANDIDATES_PDF = "candidati.pdf";
    public static final String HALLS_PDF = "sali.pdf";
    @Autowired
    private CandidateRepository candidateRepository;
    @Autowired
    private AdmissionResultRepository admissionResultRepository;
    @Value("classpath:distribustion/general_list_distributed.jrxml")
    private Resource generalListDistributedTemplate;
    @Value("classpath:distribustion/candidates_without_exam.jrxml")
    private Resource candidatesWithoutExam;
    @Value("classpath:distribustion/candidates_from_hall.jrxml")
    private Resource candidatesFromHall;
    @Value("classpath:results/general_list_results.jrxml")
    private Resource generalListResults;
    @Value("classpath:results/list_L1.jrxml")
    private Resource listL1;
    @Value("classpath:results/list_L2.jrxml")
    private Resource listL2;
    @Value("classpath:results/list_L3.jrxml")
    private Resource listL3;
    @Value("classpath:results/list_L4.jrxml")
    private Resource listL4;
    @Value("classpath:results/list_L5.jrxml")
    private Resource listL5;
    @Value("classpath:results/list_L6.jrxml")
    private Resource listL6;
    @Value("classpath:results/list_L7.jrxml")
    private Resource listL7;
    @Value("classpath:results/list_L8.jrxml")
    private Resource listL8;

    public File buildGeneralListDistributedReport() {
        List<Candidate> candidates = candidateRepository
                .findAllByCategory_AdmissionTypeOrderByLastNameAscFirstNameAsc(AdmissionType.ADMITERE);
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(candidates);
        return buildReportUsingTemplate(generalListDistributedTemplate, "lista_generala_distribuire.pdf", dataSource);
    }

    public File buildCandidatesListWithoutExam() {
        List<Candidate> candidates = candidateRepository.findAllByCategory_AdmissionTypeNot(AdmissionType.ADMITERE);
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(candidates);
        return buildReportUsingTemplate(candidatesWithoutExam, "lista_candidatilor_fara_examen.pdf", dataSource);
    }

    public File buildCandidatesListFromHall(Integer hallId) {
        List<Candidate> candidates = candidateRepository
                .findAllByHall_IdOrderByCategoryAscLastNameAscFirstNameAsc(hallId);
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(candidates);
        String fileName = "lista_candidatilor_din_sala_" + candidates.get(0).getHall().getName() + ".pdf";
        return buildReportUsingTemplate(candidatesFromHall, fileName, dataSource);
    }

    public File buildGeneralListWithGradesReport() {
        List<AdmissionResult> admissionResults = admissionResultRepository.findAll();
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(new TreeSet<>(admissionResults));
        return buildReportUsingTemplate(generalListResults, "lista_generala_rezultate.pdf", dataSource);
    }

    public File buildListL(ListAllocationType type) throws Exception {
        List<AdmissionResult> results = admissionResultRepository.findAllByListName(type);
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(new TreeSet<>(results));
        Resource template = switch (type) {
            case L1 -> listL1;
            case L2 -> listL2;
            case L3 -> listL3;
            case L4 -> listL4;
            case L5 -> listL5;
            case L6 -> listL6;
            case L7 -> listL7;
            case L8 -> listL8;
        };
        return buildReportUsingTemplate(template, "lista_" + type + ".pdf", dataSource);
    }

    public File generateReportCandidates(ReportCandidatesDto reportCandidatesDto) {
        try {
            JRDataSource dataSource = RecordDataSources.from(reportCandidatesDto.sourceList());
            return buildReport(reportCandidatesDto.columnsReport(), dataSource, CANDIDATES_TITLE, CANDIDATES_PDF);
        } catch (JRException | IOException | ClassNotFoundException e) {
            throw new ReportGenerationException("Cannot generate the candidates report", e);
        }
    }

    public File generateReportHalls(ReportHallsDto reportHallsDto) {
        try {
            JRDataSource dataSource = RecordDataSources.from(reportHallsDto.sourceList());
            return buildReport(reportHallsDto.columnsReport(), dataSource, HALLS_TITLE, HALLS_PDF);
        } catch (JRException | IOException | ClassNotFoundException e) {
            throw new ReportGenerationException("Cannot generate the halls report", e);
        }
    }

    private File buildReportUsingTemplate(Resource template, String filename, JRBeanCollectionDataSource dataSource) {
        try {
            InputStream inputStream = template.getInputStream();
            JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("createdBy", "Volocaru Sergiu Adrian");
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);
            byte[] bytes = JasperExportManager.exportReportToPdf(jasperPrint);
            LOGGER.info("Report successfully generated");
            FileOutputStream out = new FileOutputStream(filename);
            out.write(bytes);
            out.close();
            return new File(filename);
        } catch (Exception e) {
            LOGGER.error("Report generation failed", e);
            return null;
        }
    }

    private File buildReport(List<ColumnReport> columnsReport, JRDataSource dataSource, String title, String pdfName)
            throws JRException, IOException, ClassNotFoundException {
        DynamicReport dr = createJasperDesign(columnsReport, title);
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("createdBy", "Volocaru Sergiu Adrian");
        JasperPrint jasperPrint = DynamicJasperHelper.generateJasperPrint(dr, new ClassicLayoutManager(), dataSource);
        byte[] pdf = JasperExportManager.exportReportToPdf(jasperPrint);
        try (FileOutputStream out = new FileOutputStream(pdfName)) {
            out.write(pdf);
        }
        LOGGER.info("Report successfully generated");
        return new File(pdfName);
    }

    private DynamicReport createJasperDesign(List<ColumnReport> columnReports, String title)
            throws ClassNotFoundException {
        Style styleValue = new Style();
        styleValue.setPattern("##.00");
        FastReportBuilder drb = new FastReportBuilder();
        for (ColumnReport column : columnReports) {
            if (column.isReport()) {
                if (column.getDataType().equals("java.lang.Double")) {
                    drb = drb.addColumn(column.getText(), column.getField(), column.getDataType(),
                            FieldWidth.getPredefinedWidth(column.getField()), styleValue, null);
                } else {
                    drb = drb.addColumn(column.getText(), column.getField(), column.getDataType(),
                            FieldWidth.getPredefinedWidth(column.getField()));
                }
            }
        }
        for (int i = 0; i < drb.getColumns().size(); i++) {
            if (drb.getColumn(i).getStyle() == null) {
                drb.getColumn(i).setStyle(new Style());
            }
            drb.getColumn(i).getStyle().setHorizontalTextAlign(HorizontalTextAlign.CENTER);
            drb.getColumn(i).getStyle().setBorder(Border.THIN());
        }
        drb.setUseFullPageWidth(true);
        drb.setSubtitle("Acest raport a fost generat la data de " + new Date());
        DynamicReport dr = drb.build();
        dr.setTitle(title);
        return dr;
    }
}
