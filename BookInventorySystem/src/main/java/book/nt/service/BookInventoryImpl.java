package book.nt.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import book.nt.entity.Book;
import book.nt.repository.IBookRepository;
@Service("bkimpl")
public class BookInventoryImpl implements IBookInventoryService {

	@Autowired
	private IBookRepository bookRepo;
	@Override
	public String registerBook(Book book) {
		Book save = bookRepo.save(book);
		Integer bookID = save.getBookID();
		return "BookID is Saved :"+bookID;
	}
	@Override
	public String registerMultipleBook(Iterable<Book> book) {
		Iterable<Book> saveAll = bookRepo.saveAll(book);
//		List<Integer> id = new ArrayList<>();
//		saveAll.forEach(bid ->{
//			id.add(bid.getBookID());
//		});
//		return id.size()+": All Book Are Saved :";
		
		List<Integer> collect = StreamSupport.stream(saveAll.spliterator(), false).map(Book::getBookID).collect(Collectors.toList());
		return collect.size()+ ":  Book Are Saved :";
	}
	@Override
	public Iterable<Book> showAllBooks() {
		return bookRepo.findAll();
		
	}
	@Override
	public String updateBookPrice(int id, Double newPrice) {
		 return bookRepo.findById(id)
	                .map(book -> {
	                    book.setPrice(newPrice);
	                    bookRepo.save(book);
	                    return "Book price updated for ID: " + id;
	                })
	                .orElse("Book not found with ID: " + id);
	}
	@Override
	public String removeBookByID(int id) {
		   if (!bookRepo.existsById(id)) return "Book not found with ID: " + id;
	        bookRepo.deleteById(id);
	        return "Book deleted with ID: " + id;
	    }
	

}
