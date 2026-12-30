INSERT INTO hymn_books (code, name, description) VALUES
 ('SDAH', 'SDA Hymnal', 'Seventh-day Adventist Hymnal'),
 ('BRIDGE', 'Bridge Hymnal', 'KIUSDAA Bridge Hymnal collection');

INSERT INTO bible_translations (code, name, language, license_note) VALUES
 ('KJV', 'King James Version', 'en', 'Public domain outside the UK. Record the text source when verses are imported.');

INSERT INTO bible_books (testament, book_order, name, chapter_count) VALUES
 ('OLD',1,'Genesis',50),('OLD',2,'Exodus',40),('OLD',3,'Leviticus',27),('OLD',4,'Numbers',36),
 ('OLD',5,'Deuteronomy',34),('OLD',6,'Joshua',24),('OLD',7,'Judges',21),('OLD',8,'Ruth',4),
 ('OLD',9,'1 Samuel',31),('OLD',10,'2 Samuel',24),('OLD',11,'1 Kings',22),('OLD',12,'2 Kings',25),
 ('OLD',13,'1 Chronicles',29),('OLD',14,'2 Chronicles',36),('OLD',15,'Ezra',10),('OLD',16,'Nehemiah',13),
 ('OLD',17,'Esther',10),('OLD',18,'Job',42),('OLD',19,'Psalms',150),('OLD',20,'Proverbs',31),
 ('OLD',21,'Ecclesiastes',12),('OLD',22,'Song of Solomon',8),('OLD',23,'Isaiah',66),('OLD',24,'Jeremiah',52),
 ('OLD',25,'Lamentations',5),('OLD',26,'Ezekiel',48),('OLD',27,'Daniel',12),('OLD',28,'Hosea',14),
 ('OLD',29,'Joel',3),('OLD',30,'Amos',9),('OLD',31,'Obadiah',1),('OLD',32,'Jonah',4),
 ('OLD',33,'Micah',7),('OLD',34,'Nahum',3),('OLD',35,'Habakkuk',3),('OLD',36,'Zephaniah',3),
 ('OLD',37,'Haggai',2),('OLD',38,'Zechariah',14),('OLD',39,'Malachi',4),
 ('NEW',40,'Matthew',28),('NEW',41,'Mark',16),('NEW',42,'Luke',24),('NEW',43,'John',21),
 ('NEW',44,'Acts',28),('NEW',45,'Romans',16),('NEW',46,'1 Corinthians',16),('NEW',47,'2 Corinthians',13),
 ('NEW',48,'Galatians',6),('NEW',49,'Ephesians',6),('NEW',50,'Philippians',4),('NEW',51,'Colossians',4),
 ('NEW',52,'1 Thessalonians',5),('NEW',53,'2 Thessalonians',3),('NEW',54,'1 Timothy',6),('NEW',55,'2 Timothy',4),
 ('NEW',56,'Titus',3),('NEW',57,'Philemon',1),('NEW',58,'Hebrews',13),('NEW',59,'James',5),
 ('NEW',60,'1 Peter',5),('NEW',61,'2 Peter',3),('NEW',62,'1 John',5),('NEW',63,'2 John',1),
 ('NEW',64,'3 John',1),('NEW',65,'Jude',1),('NEW',66,'Revelation',22);