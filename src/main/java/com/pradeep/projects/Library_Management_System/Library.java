package com.pradeep.projects.Library_Management_System;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Library {
	private List<Book>books = new ArrayList<>();
	 private static final String FILE_PATH =
	            System.getProperty("user.dir") + File.separator +
	            "src" + File.separator +
	            "main" + File.separator +
	            "resources" + File.separator +
	            "books.txt";
	 public Library() {
		 loadFromFile();
	 }
	
	//add book
	public void addBook(Book book) {
		for (Book b : books) {
	        if (b.getTitle().equalsIgnoreCase(book.getTitle()) &&
	            b.getAuthor().equalsIgnoreCase(book.getAuthor())) {
	        	System.out.println("⚠️ Book already exists in the library.");
	            return; // Stop adding
	         }
	     }
	       
		books.add(book);
		saveToFile();
		System.out.println("✅ Book added successfully!");
	     	
	}
	
	//display all book
	public void viewBooks() {
		if(books.isEmpty()) {
			System.out.println("📭 No books in the library.");
			return;
		}
		System.out.println("\n📚 List of Books:");
		for(Book b : books) {
			b.displayInfo();
		}
	}
	
	//search book by id
	public Book searchById(int id) {
		for(Book b : books) {
			if(b.getId() == id) {
				return b;
			}
		}
		return null;
	}
	
	//search by title
	public Book searchByTitle(String title) {
		for(Book b : books) {
			if(b.getTitle().equalsIgnoreCase(title)) {
				return b;
			}
		}
		return null;
	}
	
	public void issueBook(int id) {
		for(Book b : books) {
			if(b.getId()== id) {
				if(b.isIssued()) {
					System.out.println("⚠️ Book is already issued.");
				}else {
					b.setIssued(true);
					saveToFile();
					System.out.println("✅ Book issued successfully.");
				}
				return;
			}
			
		}
		System.out.println("❌ Book not found.");
	}
	
	//return book
	public void returnBook(int id) {
	    for (Book b : books) {
	        if (b.getId() == id) {
	            if (!b.isIssued()) {
	                System.out.println("⚠️ Book was not issued.");
	            } else {
	                b.setIssued(false);
	                saveToFile();
	                System.out.println("✅ Book returned successfully.");
	            }
	            return;
	        }
	    }
	    System.out.println("❌ Book not found.");
	}
	
	 // Save books to file
    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Book b : books) {
                writer.write(b.getId() + "," + b.getTitle() + "," + b.getAuthor());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("❌ Error saving to file: " + e.getMessage());
        }
    }
    
    

    // Load books from file
    private void loadFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    int id = Integer.parseInt(parts[0]);
                    String title = parts[1];
                    String author = parts[2];
                    books.add(new Book(id, title, author));
                }
            }
        } catch (IOException e) {
            System.out.println("❌ Error loading from file: " + e.getMessage());
        }
    }
}
