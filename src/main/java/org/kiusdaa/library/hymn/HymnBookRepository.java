package org.kiusdaa.library.hymn;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HymnBookRepository extends JpaRepository<HymnBook, Integer> {
    Optional<HymnBook> findByCodeIgnoreCase(String code);
    List<HymnBook> findByActiveTrueOrderByNameAsc();
}
