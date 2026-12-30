package org.kiusdaa.library.bible;

import jakarta.persistence.*;

@Entity
@Table(name = "bible_books")
public class BibleBook {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Testament testament;

    @Column(name = "book_order", nullable = false, unique = true)
    private int bookOrder;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(name = "chapter_count", nullable = false)
    private int chapterCount;

    protected BibleBook() {}

    public Integer getId() { return id; }
    public Testament getTestament() { return testament; }
    public int getBookOrder() { return bookOrder; }
    public String getName() { return name; }
    public int getChapterCount() { return chapterCount; }
}
