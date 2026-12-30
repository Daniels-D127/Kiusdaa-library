package org.kiusdaa.library.hymn;

import java.util.List;

/** Shapes returned by the API. Entities never leave the service layer. */
public final class HymnDtos {
    private HymnDtos() {}

    public record Book(String code, String name, String description) {}
    public record Summary(String number, String title, String author) {}
    public record Stanza(int order, String kind, String text) {}
    public record Detail(String book, String number, String title, String author,
                         String crossReference, List<Stanza> stanzas) {}
}
