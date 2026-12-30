package org.kiusdaa.library.bible;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BibleBookRepository extends JpaRepository<BibleBook, Integer> {
    List<BibleBook> findAllByOrderByBookOrderAsc();
    Optional<BibleBook> findByBookOrder(int bookOrder);
    long countByTestament(Testament testament);
}