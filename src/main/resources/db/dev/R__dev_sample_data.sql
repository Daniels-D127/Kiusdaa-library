INSERT IGNORE INTO hymns (hymn_book_id, number, number_suffix, title, author)
SELECT id, 1000, '', 'Sample Hymn (test data)', 'Test' FROM hymn_books WHERE code = 'SDAH';

INSERT IGNORE INTO hymns (hymn_book_id, number, number_suffix, title, author)
SELECT id, 1000, '', 'Sample Bridge Hymn (test data)', 'Test' FROM hymn_books WHERE code = 'BRIDGE';

INSERT IGNORE INTO hymn_stanzas (hymn_id, sort_order, kind, body)
SELECT h.id, 1, 'VERSE', 'Sample verse text for testing the stanza display.'
FROM hymns h JOIN hymn_books b ON b.id = h.hymn_book_id WHERE h.number = 1000;

INSERT IGNORE INTO hymn_stanzas (hymn_id, sort_order, kind, body)
SELECT h.id, 2, 'CHORUS', 'Sample chorus text for testing.'
FROM hymns h JOIN hymn_books b ON b.id = h.hymn_book_id WHERE h.number = 1000;

INSERT IGNORE INTO bible_verses (translation_id, book_id, chapter, verse, body)
SELECT t.id, b.id, 3, 16, 'For God so loved the world, that he gave his only begotten Son, that whosoever believeth in him should not perish, but have everlasting life.'
FROM bible_translations t, bible_books b WHERE t.code = 'KJV' AND b.book_order = 43;

INSERT IGNORE INTO bible_verses (translation_id, book_id, chapter, verse, body)
SELECT t.id, b.id, 119, 105, 'Thy word is a lamp unto my feet, and a light unto my path.'
FROM bible_translations t, bible_books b WHERE t.code = 'KJV' AND b.book_order = 19;