package mapper;

import DTO.BookRequestDTO;

import Entity.Book;

public class BookMapper {

    public static Book toEntity(BookRequestDTO dto) {

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());

        return book;
    }
}
