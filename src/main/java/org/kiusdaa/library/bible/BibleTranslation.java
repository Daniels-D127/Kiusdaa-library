package org.kiusdaa.library.bible;

import jakarta.persistence.*;

@Entity
@Table(name = "bible_translations")
public class BibleTranslation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String language;

    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    protected BibleTranslation() {}

    public Integer getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getLanguage() { return language; }
    public boolean isActive() { return active; }
}
