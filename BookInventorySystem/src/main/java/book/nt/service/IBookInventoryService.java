package book.nt.service;

import book.nt.entity.Book;

public interface IBookInventoryService 
{
	public String registerBook(Book book);
	public String registerMultipleBook(Iterable<Book>book);
	public Iterable<Book> showAllBooks();                        
	public String updateBookPrice(int id, Double newPrice);     
	public String removeBookByID(int id);   
}
