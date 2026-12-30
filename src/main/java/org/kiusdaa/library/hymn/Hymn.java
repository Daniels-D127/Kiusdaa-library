package org.kiusdaa.library.hymn;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "hymns")
public class Hymn {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hymn_book_id")
    private HymnBook hymnBook;

    @Column(nullable = false)
    private int number;

    @Column(name = "number_suffix", nullable = false)
    private String numberSuffix = "";

    @Column(nullable = false)
    private String title;

    private String author;

    @Column(name = "cross_reference")
    private String crossReference;

    @OneToMany(mappedBy = "hymn", fetch = FetchType.LAZY)
    @OrderBy("sortOrder ASC")
    private List<HymnStanza> stanzas = new ArrayList<>();

    protected Hymn() {}

    public Long getId() { return id; }
    public HymnBook getHymnBook() { return hymnBook; }
    public int getNumber() { return number; }
    public String getNumberSuffix() { return numberSuffix; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCrossReference() { return crossReference; }
    public List<HymnStanza> getStanzas() { return stanzas; }

    /** The number as printed in the book, for example "192a". */
    public String getDisplayNumber() { return number + numberSuffix; }
}
