package com.booklibrary.borrowservice.borrow;
import org.springframework.data.jpa.repository.JpaRepository;import java.util.Optional;public interface BorrowRepository extends JpaRepository<BorrowRecord,Long>{Optional<BorrowRecord> findFirstByBookIdAndStatus(Long bookId,String status);}
