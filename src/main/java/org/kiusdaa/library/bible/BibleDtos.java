package org.kiusdaa.library.bible;

import java.util.List;

public final class BibleDtos {
    private BibleDtos() {}

    public record Translation(String code, String name, String language) {}
    public record Book(int order, String testament, String name, int chapterCount) {}
    public record Verse(int verse, String text) {}
    public record Chapter(String translation, String book, int bookOrder, int chapter,
                          int chapterCount, List<Verse> verses) {}
    public record SearchHit(String reference, String book, int chapter, int verse, String text) {}
}
