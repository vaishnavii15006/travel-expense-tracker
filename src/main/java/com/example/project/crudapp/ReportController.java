package com.example.project.crudapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(allowedHeaders = "*")
@RequestMapping("/api/reports")
public class ReportController {
    @Autowired
    private ReportService reportService;

    @PostMapping("/Create")
    public String createReport(@RequestBody ReportDto reportDTO) {
        return reportService.createReport(reportDTO);
    }

    @GetMapping("/get/{id}")
    public ReportDto getReport(@PathVariable("id") Long id) {
        return reportService.getReport(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteReport(@PathVariable("id") Long id) {
        return reportService.deleteReport(id);
    }

    @PutMapping("/update/{id}")
    public String updateReport(@PathVariable("id") Long id, @RequestBody ReportDto reportDTO) {
        return reportService.updateReport(id, reportDTO);
    }

}
