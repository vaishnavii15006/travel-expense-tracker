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
@RequestMapping("/api/receipts")
public class ReceiptController {
    @Autowired
    private ReceiptService receiptService;
    
    @PostMapping("/Create")
    public String createReceipt(@RequestBody ReceiptDto receiptDTO) {
        return receiptService.createReceipt(receiptDTO);
    }

    @GetMapping("/get/{id}")
    public ReceiptDto getReceipt(@PathVariable("id") Long id) {
        return receiptService.getReceipt(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteReceipt(@PathVariable("id") Long id) {
        return receiptService.deleteReceipt(id);
    }

    @PutMapping("/update/{id}")
    public String updateReceipt(@PathVariable("id") Long id, @RequestBody ReceiptDto receiptDTO) {
        return receiptService.updateReceipt(id, receiptDTO);
    }


}
