package org.kiusdaa.library.bible;

import java.util.List;
import org.kiusdaa.library.common.PageResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/bible")
public class BibleController {

    private final BibleService service;

    public BibleController(BibleService service) { this.service = service; }

    @GetMapping("/translations")
    public List<BibleDtos.Translation> translations() { return service.listTranslations(); }

    @GetMapping("/books")
    public List<BibleDtos.Book> books() { return service.listBooks(); }

    @GetMapping("/{translation}/books/{bookOrder}/chapters/{chapter}")
    public BibleDtos.Chapter chapter(@PathVariable String translation, @PathVariable int bookOrder,
                                     @PathVariable int chapter) {
        return service.chapter(translation, bookOrder, chapter);
    }

    @GetMapping("/{translation}/search")
    public PageResponse<BibleDtos.SearchHit> search(@PathVariable String translation,
                                                    @RequestParam String q,
                                                    @RequestParam(defaultValue = "0") int page,
                                                    @RequestParam(defaultValue = "20") int size) {
        return service.search(translation, q, page, size);
    }
}
