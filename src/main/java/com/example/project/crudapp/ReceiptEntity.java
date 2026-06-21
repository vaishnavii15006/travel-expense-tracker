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
@Table(name = "Receipt")
public class ReceiptEntity {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "ReceiptID")
	    private Long receiptID;

	    @Column(name = "FileName")
	    private String fileName;

	    @Column(name = "FileType")
	    private String fileType;


}
