package com.example.project.crudapp;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ExpenseServiceImpl implements ExpenseService{
	 @Autowired
	    private ExpenseRepo expenseRepo;


	@Override
	public String createBasic(ExpenseDto expenseDTO) {
		ExpenseEntity expense = new ExpenseEntity();
        expense.setAmount(expenseDTO.getAmount());
        expense.setCategory(expenseDTO.getCategory());
        expense.setDescription(expenseDTO.getDescription());
        expense.setDate(expenseDTO.getDate());
        expenseRepo.save(expense);
        return "Expense created successfully";
	}

	@Override
	public ExpenseDto getExpense(Long id) {
		Optional<ExpenseEntity> ee = expenseRepo.findById(id);
		if(ee.isPresent()) {
			ExpenseEntity expensee = ee.get();
	        ExpenseDto expenseDTO = new ExpenseDto();
	        expenseDTO.setExpenseNo(expensee.getExpenseNo());
	        expenseDTO.setAmount(expensee.getAmount());
	        expenseDTO.setCategory(expensee.getCategory());
	        expenseDTO.setDescription(expensee.getDescription());
	        expenseDTO.setDate(expensee.getDate());
	        return expenseDTO;
		}
		else {
			throw new RuntimeException("Expense not found");
		}
		
	}

	@Override
	public String deleteExpense(Long id) {
        if (expenseRepo.existsById(id)) {
            expenseRepo.deleteById(id);
            return "Expense deleted successfully";
        } else {
            return "Expense not found";
        }
	}

	@Override
	public String updateExpense(Long id, ExpenseDto expenseDTO) {
		Optional<ExpenseEntity> ee1 = expenseRepo.findById(id);
		if(ee1.isPresent()) {
			ExpenseEntity table1 = ee1.get();
	        table1.setAmount(expenseDTO.getAmount());
	        table1.setCategory(expenseDTO.getCategory());
	        table1.setDescription(expenseDTO.getDescription());
	        table1.setDate(expenseDTO.getDate());
	        expenseRepo.save(table1);
	        return "Expense updated successfully";
			
		}
		return "Expense not found";
	}

}
