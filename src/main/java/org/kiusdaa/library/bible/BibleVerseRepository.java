package org.kiusdaa.library.bible;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BibleVerseRepository extends JpaRepository<BibleVerse, Long> {

    List<BibleVerse> findByTranslationAndBookAndChapterOrderByVerseAsc(
            BibleTranslation translation, BibleBook book, int chapter);

    @Query(value = "select v from BibleVerse v join fetch v.book "
            + "where v.translation = :translation and lower(v.body) like lower(concat('%', :term, '%')) "
            + "order by v.book.bookOrder, v.chapter, v.verse",
            countQuery = "select count(v) from BibleVerse v "
            + "where v.translation = :translation and lower(v.body) like lower(concat('%', :term, '%'))")
    Page<BibleVerse> search(@Param("translation") BibleTranslation translation,
                            @Param("term") String term, Pageable pageable);
}
