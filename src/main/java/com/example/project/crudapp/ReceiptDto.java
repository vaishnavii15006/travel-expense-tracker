package com.example.project.crudapp;

import lombok.Data;

@Data
public class ReceiptDto {
    private Long receiptID;
    private String fileName;
    private String fileType;

}
