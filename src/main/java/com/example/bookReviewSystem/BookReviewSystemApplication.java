package com.example.bookReviewSystem;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BookReviewSystemApplication {

    public static Logger log =LoggerFactory.getLogger(BookReviewSystemApplication.class);

	public static void main(String[] args) {

        log.info("Start main controller info ");

        SpringApplication.run(BookReviewSystemApplication.class, args);
	}

}
