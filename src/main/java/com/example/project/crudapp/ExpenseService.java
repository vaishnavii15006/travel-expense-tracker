package com.example.project.crudapp;

public interface ExpenseService {

	String createBasic(ExpenseDto expenseDTO);

	ExpenseDto getExpense(Long id);

	String deleteExpense(Long id);

	String updateExpense(Long id, ExpenseDto expenseDTO);

}
