package com.booklibrary.bookservice.book;
import jakarta.validation.constraints.NotBlank;public record BookRequest(@NotBlank String title,@NotBlank String author,String isbn,boolean available){}
