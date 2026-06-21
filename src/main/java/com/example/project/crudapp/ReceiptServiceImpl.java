package com.example.project.crudapp;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReceiptServiceImpl implements ReceiptService{
    @Autowired
    private ReceiptRepo receiptRepo;

	@Override
	public String createReceipt(ReceiptDto receiptDTO) {
        ReceiptEntity receipt = new ReceiptEntity();
        receipt.setFileName(receiptDTO.getFileName());
        receipt.setFileType(receiptDTO.getFileType());
        receiptRepo.save(receipt);
        return "Receipt created successfully";
	}

	@Override
	public ReceiptDto getReceipt(Long id) {
		Optional<ReceiptEntity> re = receiptRepo.findById(id);
		if(re.isPresent()) {
			ReceiptEntity receipt1 = re.get();
			ReceiptDto receiptDTO = new ReceiptDto();
	        receiptDTO.setFileName(receipt1.getFileName());
	        receiptDTO.setFileType(receipt1.getFileType());
	        receiptRepo.save(receipt1);
	        return receiptDTO;
		}
		else {
			throw new RuntimeException("Data not found");
		}
	}

	@Override
	public String deleteReceipt(Long id) {
        if (receiptRepo.existsById(id)) {
            receiptRepo.deleteById(id);
            return "Receipt deleted successfully";
        } else {
            return "Receipt not found";
        }
	}

	@Override
	public String updateReceipt(Long id, ReceiptDto receiptDTO) {
		Optional<ReceiptEntity> re1 = receiptRepo.findById(id);
		if(re1.isPresent()) {
			ReceiptEntity rec = re1.get();
	        rec.setFileName(receiptDTO.getFileName());
	        rec.setFileType(receiptDTO.getFileType());
	        // Update other fields if needed
	        receiptRepo.save(rec);
	        return "Receipt updated successfully";
	    }
		return "Data not found";
	}

}
