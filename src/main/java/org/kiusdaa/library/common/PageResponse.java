package org.kiusdaa.library.common;

import java.util.List;
import org.springframework.data.domain.Page;

/** Our  own page shape, so the API does not depend on Spring's intrnal page class. */
public record PageResponse<T>(List<T> items, int page, int size, long totalItems, int totalPages) {
    public static <T> PageResponse<T> from(Page<T> p) {
        return new PageResponse<>(p.getContent(), p.getNumber(), p.getSize(), p.getTotalElements(), p.getTotalPages());
    }
    
}
