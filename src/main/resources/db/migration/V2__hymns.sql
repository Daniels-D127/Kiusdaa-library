CREATE TABLE hymn_books (
  id SMALLINT NOT NULL AUTO_INCREMENT,
  code VARCHAR(20) NOT NULL,
  name VARCHAR(100) NOT NULL,
  description VARCHAR(255) NULL,
  license_note VARCHAR(255) NULL,
  is_active BOOLEAN NOT NULL DEFAULT TRUE,
  PRIMARY KEY (id),
  UNIQUE KEY uk_hymn_books_code (code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE hymns (
  id BIGINT NOT NULL AUTO_INCREMENT,
  hymn_book_id SMALLINT NOT NULL,
  number INT NOT NULL,
  number_suffix VARCHAR(5) NOT NULL DEFAULT '',
  title VARCHAR(200) NOT NULL,
  author VARCHAR(150) NULL,
  cross_reference VARCHAR(100) NULL,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  -- The same number can exist in different books, never twice in one book.
  UNIQUE KEY uk_hymns_book_number (hymn_book_id, number, number_suffix),
  KEY ix_hymns_title (title),
  CONSTRAINT fk_hymns_book FOREIGN KEY (hymn_book_id) REFERENCES hymn_books (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE hymn_stanzas (
  id BIGINT NOT NULL AUTO_INCREMENT,
  hymn_id BIGINT NOT NULL,
  sort_order SMALLINT NOT NULL,
  kind VARCHAR(10) NOT NULL,
  body TEXT NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY uk_stanza_order (hymn_id, sort_order),
  CONSTRAINT ck_stanza_kind CHECK (kind IN ('VERSE','CHORUS')),
  CONSTRAINT fk_stanza_hymn FOREIGN KEY (hymn_id) REFERENCES hymns (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;