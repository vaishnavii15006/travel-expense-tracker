package com.example.project.crudapp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "Report")
public class ReportEntity {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "ReportID")
	    private Long reportID;

	    @Column(name = "DateRange")
	    private String dateRange;

	    @Column(name = "ExportType")
	    private String exportType;

}
