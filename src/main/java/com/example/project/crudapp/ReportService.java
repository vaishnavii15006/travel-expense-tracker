package com.example.project.crudapp;

public interface ReportService {

	String createReport(ReportDto reportDTO);

	ReportDto getReport(Long id);

	String deleteReport(Long id);

	String updateReport(Long id, ReportDto reportDTO);

}
