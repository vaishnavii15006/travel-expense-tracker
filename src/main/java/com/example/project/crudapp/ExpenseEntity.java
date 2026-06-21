package com.example.project.crudapp;

import jakarta.persistence.Column;
import java.util.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "Expense")
public class ExpenseEntity {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ExpenseNo")
    private Long expenseNo;

    @Column(name = "Amount")
    private Double amount;

    @Column(name = "Category")
    private String category;

    @Column(name = "Description")
    private String description;

    @Column(name = "Date")
    private Date date;

	public void setAmount(double amount2) {
		// TODO Auto-generated method stub
		
	}

	public void setCategory(String category2) {
		// TODO Auto-generated method stub
		
	}

	public void setDescription(String description2) {
		// TODO Auto-generated method stub
		
	}

	public void setDate(Date date2) {
		// TODO Auto-generated method stub
		
	}

	public Long getExpenseNo() {
		// TODO Auto-generated method stub
		return null;
	}

	public double getAmount() {
		// TODO Auto-generated method stub
		return 0;
	}

	public String getCategory() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getDescription() {
		// TODO Auto-generated method stub
		return null;
	}

	public Date getDate() {
		// TODO Auto-generated method stub
		return null;
	}

}
