package com.example.project.crudapp;
import java.util.Date;

import lombok.Data;

@Data
public class ExpenseDto {
	 private Long expenseNo;
	 private Double amount;
	 private String category;
	 private String description;
	 private Date date;
	 private Long userID;
	 private Long groupID;
	public Long getExpenseNo() {
		return expenseNo;
	}
	public void setExpenseNo(Long expenseNo) {
		this.expenseNo = expenseNo;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public Long getUserID() {
		return userID;
	}
	public void setUserID(Long userID) {
		this.userID = userID;
	}
	public Long getGroupID() {
		return groupID;
	}
	public void setGroupID(Long groupID) {
		this.groupID = groupID;
	}

}
