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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:3000", allowedHeaders = "*")
@RequestMapping("/api/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @PostMapping("/Create")
    public String createExpense(@RequestBody ExpenseDto expenseDTO) {
        return expenseService.createBasic(expenseDTO);
    }

    @GetMapping("/get/{id}")
    public ExpenseDto getExpense(@PathVariable("id") Long id) {
        return expenseService.getExpense(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteExpense(@PathVariable("id") Long id) {
        return expenseService.deleteExpense(id);
    }

    @PutMapping("/update/{id}")
    public String updateExpense(@PathVariable("id") Long id, @RequestBody ExpenseDto expenseDTO) {
        return expenseService.updateExpense(id, expenseDTO);
    }

}
