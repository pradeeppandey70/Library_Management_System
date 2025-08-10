package com.pradeep.projects.Library_Management_System;

import java.util.Scanner;

public class LibraryApp {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Library library = new Library();
		int choice;
		do {
			System.out.println("\n=== 📚 Library Menu ===");
			System.out.println("1. Add Book");
			System.out.println("2. View Books");
			System.out.println("3. Search by ID");
			System.out.println("4. Search by Title");
			System.out.println("5. Issue Book");
			System.out.println("6. Return Book");
			System.out.println("0. Exit");
			System.out.println("Enter your choice: ");
			choice = sc.nextInt();
			sc.nextLine();
			
			switch(choice) {
			case 1:
				 System.out.print("Enter Book ID: ");
                 int id = sc.nextInt();
                 sc.nextLine();
                 System.out.print("Enter Title: ");
                 String title = sc.nextLine();
                 System.out.print("Enter Author: ");
                 String author = sc.nextLine();
                 library.addBook(new Book(id, title, author));
                 break;
                 
			case 2:
				library.viewBooks();
				break;
				
			case 3:
				System.out.print("Enter Book ID to search: ");
                int searchId = sc.nextInt();
                Book foundById = library.searchById(searchId);
                if(foundById != null) {
                	foundById.displayInfo();
                }else {
                	System.out.println("❌ Book not found.");
                	
                }
                break;
                
			case 4:
				System.out.print("Enter book title to search: ");
				String searchTitle = sc.nextLine();
				Book foundByTitle = library.searchByTitle(searchTitle);
				if(foundByTitle != null) {
					foundByTitle.displayInfo();	
				}
				break;
				
			case 5:
			    System.out.print("Enter Book ID to issue: ");
			    int issueId = sc.nextInt();
			    library.issueBook(issueId);
			    break;

			case 6:
			    System.out.print("Enter Book ID to return: ");
			    int returnId = sc.nextInt();
			    library.returnBook(returnId);
			    break;
				
			case 0:
				System.out.println("👋 Exiting .....");
				break;
				
			default:
				System.out.println("⚠️ Invalid choice!");
			}
			
		}while(choice != 0);	
		
		sc.close();
	}

}
