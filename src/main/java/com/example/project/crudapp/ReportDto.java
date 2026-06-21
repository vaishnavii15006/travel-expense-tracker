package com.example.project.crudapp;

import lombok.Data;

@Data
public class ReportDto {
    private Long reportID;
    private String dateRange;
    private String exportType;

}
