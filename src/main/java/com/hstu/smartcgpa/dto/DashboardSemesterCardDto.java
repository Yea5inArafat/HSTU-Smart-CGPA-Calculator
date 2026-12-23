package com.hstu.smartcgpa.dto;

import java.math.BigDecimal;

public record DashboardSemesterCardDto(
        int levelNumber,
        int semesterNumber,
        String semesterName,
        Long primarySemesterId,
        int academicYearCount,
        BigDecimal gpa,
        BigDecimal credits,
        BigDecimal passedCredits,
        BigDecimal passPercentage,
        Boolean promoted,
        String promotionStatus,
        int courseCount,
        int failedCourseCount,
        Integer maxAllowedF,
        String resultStatus
) {
}
