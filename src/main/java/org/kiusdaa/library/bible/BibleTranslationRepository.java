package org.kiusdaa.library.bible;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BibleTranslationRepository extends JpaRepository<BibleTranslation, Integer> {
    Optional<BibleTranslation> findByCodeIgnoreCase(String code);
    List<BibleTranslation> findByActiveTrueOrderByNameAsc();
}
