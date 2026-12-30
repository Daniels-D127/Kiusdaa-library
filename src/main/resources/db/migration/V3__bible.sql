CREATE TABLE bible_translations (
  id SMALLINT NOT NULL AUTO_INCREMENT,
  code VARCHAR(10) NOT NULL,
  name VARCHAR(100) NOT NULL,
  language VARCHAR(10) NOT NULL DEFAULT 'en',
  license_note VARCHAR(255) NULL,
  is_active BOOLEAN NOT NULL DEFAULT TRUE,
  PRIMARY KEY (id),
  UNIQUE KEY uk_translations_code (code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE bible_books (
  id SMALLINT NOT NULL AUTO_INCREMENT,
  testament VARCHAR(3) NOT NULL,
  book_order SMALLINT NOT NULL,
  name VARCHAR(40) NOT NULL,
  chapter_count SMALLINT NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY uk_books_order (book_order),
  UNIQUE KEY uk_books_name (name),
  CONSTRAINT ck_books_testament CHECK (testament IN ('OLD','NEW'))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE bible_verses (
  id BIGINT NOT NULL AUTO_INCREMENT,
  translation_id SMALLINT NOT NULL,
  book_id SMALLINT NOT NULL,
  chapter SMALLINT NOT NULL,
  verse SMALLINT NOT NULL,
  body TEXT NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY uk_verse_ref (translation_id, book_id, chapter, verse),
  CONSTRAINT fk_verse_translation FOREIGN KEY (translation_id) REFERENCES bible_translations (id),
  CONSTRAINT fk_verse_book FOREIGN KEY (book_id) REFERENCES bible_books (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;