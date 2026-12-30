package com.booklibrary.borrowservice.borrow;
import jakarta.validation.constraints.*;public record BorrowRequest(@NotNull Long bookId,@NotBlank String borrower){}
