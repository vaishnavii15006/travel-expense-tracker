package com.example.project.crudapp;

public interface ReceiptService {

	String createReceipt(ReceiptDto receiptDTO);

	ReceiptDto getReceipt(Long id);

	String deleteReceipt(Long id);

	String updateReceipt(Long id, ReceiptDto receiptDTO);

}
