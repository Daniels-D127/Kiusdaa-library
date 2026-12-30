package org.kiusdaa.library.hymn;

import jakarta.persistence.*;

@Entity
@Table(name = "hymn_stanzas")
public class HymnStanza {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hymn_id")
    private Hymn hymn;

    @Column(name = "sort_order", nullable = false)
    private int sortOrder;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StanzaKind kind;

    @Column(nullable = false)
    private String body;

    protected HymnStanza() {}

    public int getSortOrder() { return sortOrder; }
    public StanzaKind getKind() { return kind; }
    public String getBody() { return body; }
}
