package book.nt.repository;


import org.springframework.data.repository.CrudRepository;

import book.nt.entity.Book;


public interface IBookRepository extends CrudRepository<Book,Integer> {

}
