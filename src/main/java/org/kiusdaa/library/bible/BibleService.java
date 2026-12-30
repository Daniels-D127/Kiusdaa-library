package org.kiusdaa.library.bible;

import java.util.List;
import org.kiusdaa.library.common.BadRequestException;
import org.kiusdaa.library.common.NotFoundException;
import org.kiusdaa.library.common.PageResponse;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class BibleService {

    private final BibleTranslationRepository translations;
    private final BibleBookRepository books;
    private final BibleVerseRepository verses;

    public BibleService(BibleTranslationRepository translations, BibleBookRepository books,
                        BibleVerseRepository verses) {
        this.translations = translations;
        this.books = books;
        this.verses = verses;
    }

    public List<BibleDtos.Translation> listTranslations() {
        return translations.findByActiveTrueOrderByNameAsc().stream()
                .map(t -> new BibleDtos.Translation(t.getCode(), t.getName(), t.getLanguage()))
                .toList();
    }

    public List<BibleDtos.Book> listBooks() {
        return books.findAllByOrderByBookOrderAsc().stream()
                .map(b -> new BibleDtos.Book(b.getBookOrder(), b.getTestament().name(), b.getName(), b.getChapterCount()))
                .toList();
    }

    public BibleDtos.Chapter chapter(String translationCode, int bookOrder, int chapter) {
        BibleTranslation translation = findTranslation(translationCode);
        BibleBook book = books.findByBookOrder(bookOrder)
                .orElseThrow(() -> new NotFoundException("The Bible has books numbered 1 to 66."));
        if (chapter < 1 || chapter > book.getChapterCount()) {
            throw new NotFoundException(book.getName() + " has chapters 1 to " + book.getChapterCount() + ".");
        }
        List<BibleDtos.Verse> list = verses
                .findByTranslationAndBookAndChapterOrderByVerseAsc(translation, book, chapter).stream()
                .map(v -> new BibleDtos.Verse(v.getVerse(), v.getBody()))
                .toList();
        if (list.isEmpty()) {
            throw new NotFoundException(book.getName() + " " + chapter + " has not been loaded yet.");
        }
        return new BibleDtos.Chapter(translation.getCode(), book.getName(), book.getBookOrder(),
                chapter, book.getChapterCount(), list);
    }

    public PageResponse<BibleDtos.SearchHit> search(String translationCode, String query, int page, int size) {
        String term = query == null ? "" : query.trim();
        if (term.length() < 3) {
            throw new BadRequestException("Type at least 3 letters to search.");
        }
        BibleTranslation translation = findTranslation(translationCode);
        var result = verses.search(translation, term,
                PageRequest.of(Math.max(page, 0), Math.min(Math.max(size, 1), 50)));
        return PageResponse.from(result.map(v -> new BibleDtos.SearchHit(
                v.getBook().getName() + " " + v.getChapter() + ":" + v.getVerse(),
                v.getBook().getName(), v.getChapter(), v.getVerse(), v.getBody())));
    }

    private BibleTranslation findTranslation(String code) {
        return translations.findByCodeIgnoreCase(code == null ? "" : code.trim())
                .filter(BibleTranslation::isActive)
                .orElseThrow(() -> new NotFoundException("There is no Bible translation called " + code + "."));
    }
}
