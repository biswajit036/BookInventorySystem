package book.nt.runners;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import book.nt.entity.Book;
import book.nt.service.IBookInventoryService;
@Component
public class CrudRepoTest implements CommandLineRunner 
{

	@Autowired
	private IBookInventoryService bookService;
	@Override
	public void run(String... args) throws Exception 
	{
		 Scanner sc = new Scanner(System.in);
	        boolean exit = false;

	        while (!exit) 
	        {
	            System.out.println("\n=== Book Inventory Menu ===");
	            System.out.println("1. Add Single Book");
	            System.out.println("2. Add Multiple Books");
	            System.out.println("3. View All Books");
	            System.out.println("4. Update Book Price");
	            System.out.println("5. Delete Book by ID");
	            System.out.println("6. Exit");
	            System.out.print("Enter your choice: ");
	            int choice = sc.nextInt();
	            sc.nextLine(); // consume newline

	            switch (choice) 
	            {
	             case 1:
	            	 	System.out.print("Enter Title: ");
	                    String title = sc.nextLine();
	                    System.out.print("Enter Author: ");
	                    String author = sc.nextLine();
	                    System.out.print("Enter Price: ");
	                    Double price = sc.nextDouble();
	                    sc.nextLine();
	                    System.out.print("Enter Category: ");
	                    String category = sc.nextLine();

	                    Book book = new Book(title, author, price,category);
	                    System.out.println(bookService.registerBook(book));
	                    break;
	             case 2:
	            	 System.out.println("How Many Books to Add ?");
	            	 int n = sc.nextInt();
	            	 sc.nextLine();
	            	 
	            	 ArrayList<Book> books = new ArrayList<>();
	            	 for (int i = 0; i < n; i++) {
	                        System.out.println("Book " + (i + 1));
	                        System.out.print("Enter Title: ");
	                        String t = sc.nextLine();
	                        System.out.print("Enter Author: ");
	                        String a = sc.nextLine();
	                        System.out.print("Enter Price: ");
	                        Double p = sc.nextDouble();
	                        sc.nextLine();
	                        System.out.print("Enter Category: ");
	                        String c = sc.nextLine();
	                        Book b = new Book(t, a, p,c);
	                        books.add(b);
	                    }
	                    System.out.println(bookService.registerMultipleBook(books));
	                    break;
	                    
	             	case 3: 
	                    Iterable<Book> allBooks = bookService.showAllBooks();
	                    allBooks.forEach(System.out::println);
	                    break;

	                case 4: 
	                    System.out.print("Enter Book ID: ");
	                    int id = sc.nextInt();
	                    System.out.print("Enter new Price: ");
	                    Double newPrice = sc.nextDouble();
	                    sc.nextLine();
	                    System.out.println(bookService.updateBookPrice(id, newPrice));
	                    break;

	                case 5: 
	                    System.out.print("Enter Book ID to delete: ");
	                    int delId = sc.nextInt();
	                    sc.nextLine();
	                    System.out.println(bookService.removeBookByID(delId));
	                    break;

	                case 6:
	                    exit = true;
	                    System.out.println("Exiting Book Inventory System...");
	                    break;
	                    
	             default:
	                    System.out.println("Invalid choice! Try again.");
	            }
	            
	        }
	        sc.close();
	            

	}
	
}
