/*
    Project: RecentFailureDto.java
    Author: 자동 생성
    Date of creation: 2025.12.04
*/
package com.example.SWEnginnering2025.dto.failure;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Builder
public class RecentFailureDto {
    private Long failureId;
    private Long goalId;
    private String goalTitle;
    private String category;
    private LocalDate date;
    private String memo;
    private List<FailureTagDto> tags;
}

