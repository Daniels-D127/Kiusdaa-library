package org.kiusdaa.library.bible;

import jakarta.persistence.*;

@Entity
@Table(name = "bible_verses")
public class BibleVerse {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "translation_id")
    private BibleTranslation translation;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "book_id")
    private BibleBook book;

    @Column(nullable = false)
    private int chapter;

    @Column(nullable = false)
    private int verse;

    @Column(nullable = false)
    private String body;

    protected BibleVerse() {}

    public BibleBook getBook() { return book; }
    public int getChapter() { return chapter; }
    public int getVerse() { return verse; }
    public String getBody() { return body; }
}
