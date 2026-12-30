package org.kiusdaa.library.hymn;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface HymnRepository extends JpaRepository<Hymn, Long> {

    Page<Hymn> findByHymnBook(HymnBook hymnBook, Pageable pageable);

    Page<Hymn> findByHymnBookAndNumber(HymnBook hymnBook, int number, Pageable pageable);

    /** Title or lyrics contain the term. Always limited to one hymn book. */
    @Query(value = "select h from Hymn h where h.hymnBook = :book and ("
            + "lower(h.title) like lower(concat('%', :term, '%')) or exists ("
            + "select 1 from HymnStanza s where s.hymn = h and lower(s.body) like lower(concat('%', :term, '%'))))",
            countQuery = "select count(h) from Hymn h where h.hymnBook = :book and ("
            + "lower(h.title) like lower(concat('%', :term, '%')) or exists ("
            + "select 1 from HymnStanza s where s.hymn = h and lower(s.body) like lower(concat('%', :term, '%'))))")
    Page<Hymn> search(@Param("book") HymnBook book, @Param("term") String term, Pageable pageable);

    @Query("select h from Hymn h join fetch h.hymnBook left join fetch h.stanzas "
            + "where h.hymnBook = :book and h.number = :number and h.numberSuffix = :suffix")
    Optional<Hymn> findDetail(@Param("book") HymnBook book, @Param("number") int number, @Param("suffix") String suffix);
}
