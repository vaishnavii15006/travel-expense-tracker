package com.example.project.crudapp;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReportServiceImpl implements ReportService{

    @Autowired
    private ReportRepo reportRepo;

	@Override
	public String createReport(ReportDto reportDTO) {
        ReportEntity report = new ReportEntity();
        report.setDateRange(reportDTO.getDateRange());
        report.setExportType(reportDTO.getExportType());
        reportRepo.save(report);
        return "Report created successfully";
	}

	@Override
	public ReportDto getReport(Long id) {
		Optional<ReportEntity> ren = reportRepo.findById(id);
		if(ren.isPresent()) {
			ReportEntity rep = ren.get();
	        ReportDto reportDTO = new ReportDto();
	        reportDTO.setReportID(rep.getReportID());
	        reportDTO.setDateRange(rep.getDateRange());
	        reportDTO.setExportType(rep.getExportType());
	        return reportDTO;
		}
		else {
			throw new RuntimeException("Report not found");
		}
	}

	@Override
	public String deleteReport(Long id) {
        if (reportRepo.existsById(id)) {
            reportRepo.deleteById(id);
            return "Report deleted successfully";
        } else {
            return "Report not found";
        }
	}

	@Override
	public String updateReport(Long id, ReportDto reportDTO) {
		Optional<ReportEntity> ren1 = reportRepo.findById(id);
		if(ren1.isPresent()) {
			ReportEntity repo = ren1.get();
	        repo.setDateRange(reportDTO.getDateRange());
	        repo.setExportType(reportDTO.getExportType());
	        reportRepo.save(repo);
	        return "Report updated successfully";
	    }
		return "Report not found";
	}
}

