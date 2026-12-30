package org.kiusdaa.library.hymn;

import java.util.Comparator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.List;
import org.kiusdaa.library.common.BadRequestException;
import org.kiusdaa.library.common.NotFoundException;
import org.kiusdaa.library.common.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class HymnService {

    private static final Pattern REFERENCE = Pattern.compile("^(\\d{1,4})([a-z]?)$");

    private final HymnBookRepository books;
    private final HymnRepository hymns;

    public HymnService(HymnBookRepository books, HymnRepository hymns) {
        this.books = books;
        this.hymns = hymns;
    }

    public List<HymnDtos.Book> listBooks() {
        return books.findByActiveTrueOrderByNameAsc().stream()
                .map(b -> new HymnDtos.Book(b.getCode(), b.getName(), b.getDescription()))
                .toList();
    }

    /** Lists hymns of one book. The query can be a hymn number, or words from the title or lyrics. */
    public PageResponse<HymnDtos.Summary> list(String bookCode, String query, int page, int size) {
        HymnBook book = findBook(bookCode);
        Pageable pageable = PageRequest.of(Math.max(page, 0), Math.min(Math.max(size, 1), 100),
                Sort.by("number", "numberSuffix"));
        String term = query == null ? "" : query.trim();

        Page<Hymn> result;
        if (term.isEmpty()) {
            result = hymns.findByHymnBook(book, pageable);
        } else if (term.matches("\\d{1,4}")) {
            result = hymns.findByHymnBookAndNumber(book, Integer.parseInt(term), pageable);
        } else {
            if (term.length() < 2) {
                throw new BadRequestException("Type at least 2 letters to search.");
            }
            result = hymns.search(book, term, pageable);
        }
        return PageResponse.from(result.map(h -> new HymnDtos.Summary(h.getDisplayNumber(), h.getTitle(), h.getAuthor())));
    }

    /** reference is the printed number, such as "82" or "192a". */
    public HymnDtos.Detail get(String bookCode, String reference) {
        HymnBook book = findBook(bookCode);
        Matcher m = REFERENCE.matcher(reference == null ? "" : reference.trim().toLowerCase());
        if (!m.matches()) {
            throw new BadRequestException("A hymn number looks like 82 or 192a.");
        }
        Hymn hymn = hymns.findDetail(book, Integer.parseInt(m.group(1)), m.group(2))
                .orElseThrow(() -> new NotFoundException(
                        "No hymn " + reference + " in the " + book.getName() + "."));
        return new HymnDtos.Detail(book.getCode(), hymn.getDisplayNumber(), hymn.getTitle(), hymn.getAuthor(),
                hymn.getCrossReference(),
                hymn.getStanzas().stream()
                        .sorted(Comparator.comparingInt(HymnStanza::getSortOrder))
                        .map(s -> new HymnDtos.Stanza(s.getSortOrder(), s.getKind().name(), s.getBody()))
                        .toList());
    }

    private HymnBook findBook(String code) {
        return books.findByCodeIgnoreCase(code == null ? "" : code.trim())
                .filter(HymnBook::isActive)
                .orElseThrow(() -> new NotFoundException("There is no hymn collection called " + code + "."));
    }
}
