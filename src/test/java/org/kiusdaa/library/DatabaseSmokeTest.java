package org.kiusdaa.library;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.kiusdaa.library.bible.BibleBookRepository;
import org.kiusdaa.library.bible.BibleService;
import org.kiusdaa.library.bible.Testament;
import org.kiusdaa.library.common.NotFoundException;
import org.kiusdaa.library.hymn.HymnBookRepository;
import org.kiusdaa.library.hymn.HymnService;
import org.kiusdaa.library.user.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/** Needs MySQL running and DB_USER / DB_PASSWORD set. Uses the dev profile for sample data. */
@SpringBootTest
@ActiveProfiles("dev")
class DatabaseSmokeTest {

    @Autowired RoleRepository roles;
    @Autowired BibleBookRepository bibleBooks;
    @Autowired HymnBookRepository hymnBooks;
    @Autowired HymnService hymnService;
    @Autowired BibleService bibleService;

    @Test
    void fourRolesAreSeeded() {
        assertEquals(4, roles.count());
    }

    @Test
    void bibleHas66BooksSplit39And27() {
        assertEquals(66, bibleBooks.count());
        assertEquals(39, bibleBooks.countByTestament(Testament.OLD));
        assertEquals(27, bibleBooks.countByTestament(Testament.NEW));
    }

    @Test
    void twoHymnCollectionsExist() {
        assertEquals(2, hymnBooks.count());
    }

    @Test
    void sameHymnNumberStaysSeparateBetweenCollections() {
        assertEquals("Sample Hymn (test data)", hymnService.get("SDAH", "1000").title());
        assertEquals("Sample Bridge Hymn (test data)", hymnService.get("BRIDGE", "1000").title());
    }

    @Test
    void unknownHymnGivesNotFound() {
        assertThrows(NotFoundException.class, () -> hymnService.get("SDAH", "999"));
    }

    @Test
    void keywordSearchFindsJohn316() {
        var result = bibleService.search("KJV", "everlasting life", 0, 10);
        assertTrue(result.totalItems() >= 1);
        assertEquals("John 3:16", result.items().get(0).reference());
    }
}
