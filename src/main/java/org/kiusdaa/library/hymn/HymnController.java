package org.kiusdaa.library.hymn;

import java.util.List;
import org.kiusdaa.library.common.PageResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/hymnals")
public class HymnController {

    private final HymnService service;

    public HymnController(HymnService service) { this.service = service; }

    @GetMapping
    public List<HymnDtos.Book> books() { return service.listBooks(); }

    @GetMapping("/{code}/hymns")
    public PageResponse<HymnDtos.Summary> list(@PathVariable String code,
                                               @RequestParam(required = false) String q,
                                               @RequestParam(defaultValue = "0") int page,
                                               @RequestParam(defaultValue = "50") int size) {
        return service.list(code, q, page, size);
    }

    @GetMapping("/{code}/hymns/{reference}")
    public HymnDtos.Detail get(@PathVariable String code, @PathVariable String reference) {
        return service.get(code, reference);
    }
}
