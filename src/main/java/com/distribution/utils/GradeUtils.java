package com.distribution.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class GradeUtils {

    public static double calculateAverageWriteTest(Double firstGrade, Double secondGrade) {
        Double testGrade = (firstGrade + secondGrade) / 2;
        BigDecimal result = new BigDecimal(testGrade);
        return result.setScale(2, RoundingMode.FLOOR).doubleValue();
    }

    public static double calculateFinalResult(Double writeTest, Double bacBestGrade, Double bacGrade) {
        Double result = writeTest * 0.5 + bacBestGrade * 0.25 + bacGrade * 0.25;
        return (new BigDecimal(result)).setScale(2, RoundingMode.FLOOR).doubleValue();
    }
}
