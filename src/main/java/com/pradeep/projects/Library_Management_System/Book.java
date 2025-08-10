package com.pradeep.projects.Library_Management_System;

public class Book {
	
	private int id;
	private String title;
	private String author;
	private boolean isIssued;
	
	public Book(int id, String title, String author) {
		this.id = id;
		this.title = title;
		this.author = author;
		this.isIssued = false;
	}
	
	//getter methods
	public int getId() {
		return id;
	}
	
	public String getTitle() {
		return title;
	}
	
	public String getAuthor() {
		return author;
	}
	
	public boolean isIssued() {
		return isIssued;
	}
	
	public void setIssued(boolean isIssued) {
		this.isIssued = isIssued; 
	}
	
	//actions
	public void issue() {
		isIssued = true;
	}
	
	public void returnBook() {
		isIssued = false;
	}
	
	 // Display
    public void displayInfo() {
        System.out.printf(
            "ID: %-3d | Title: %-20s | Author: %-15s | Issued: %s%n",
            id, title, author, isIssued ? "Yes" : "No"
        );
    }

}
