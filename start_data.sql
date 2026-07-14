INSERT INTO profiles (login, password, role) VALUES
    ('john_doe', '$2a$10$8.KclWgzKbe.oNoU.E1y1u2FfD41t.7vR6w1vRz2vM6S9K7s8H1/i', 'CUSTOMER'),
    ('jane_smith', '$2a$10$8.KclWgzKbe.oNoU.E1y1u2FfD41t.7vR6w1vRz2vM6S9K7s8H1/i', 'CUSTOMER'),
    ('staff_alice', '$2a$10$8.KclWgzKbe.oNoU.E1y1u2FfD41t.7vR6w1vRz2vM6S9K7s8H1/i', 'EMPLOYEE'),
    ('admin_bob', '$2a$10$8.KclWgzKbe.oNoU.E1y1u2FfD41t.7vR6w1vRz2vM6S9K7s8H1/i', 'ADMIN');


INSERT INTO carts (profile_id) VALUES
                                   (1),
                                   (2);


INSERT INTO books (name, author, language, year_of_publishing, genre, annotation, number_of_pages, rating, is_new, book_image_url, price, quantity_in_stock) VALUES
     (
         'The Great Gatsby', 'F. Scott Fitzgerald', 'EN', '1925', 'Classic Fiction',
         'A portrait of the Jazz Age in all its decadence and excess.',
         180, 5, false, 'https://example.com/images/gatsby.jpg', 12.99, 50
     ),
     (
         'To Kill a Mockingbird', 'Harper Lee', 'EN', '1960', 'Classic Fiction',
         'A gripping, heart-wrenching, and wholly remarkable tale of coming-of-age in a South poisoned by virulent prejudice.',
         281, 5, false, 'https://example.com/images/mockingbird.jpg', 14.99, 45
     ),
     (
         'Project Hail Mary', 'Andy Weir', 'EN', '2021', 'Sci-Fi',
         'A lone astronaut must save the earth from an extinction-level event.',
         476, 5, true, 'https://example.com/images/hail-mary.jpg', 18.50, 30
     ),
     (
         'The Hobbit', 'J.R.R. Tolkien', 'EN', '1937', 'Fantasy',
         'Bilbo Baggins is a hobbit who enjoys a comfortable, unambitious life, rarely traveling any farther than his pantry.',
         310, 5, false, 'https://example.com/images/hobbit.jpg', 15.00, 25
     );

INSERT INTO carts_books_in_cart (cart_id, books_in_cart_id) VALUES
                                                                (1, 1),
                                                                (1, 3),
                                                                (2, 4);


INSERT INTO orders (profile_id, status) VALUES
                                            (1, 'PROCESSING'),
                                            (2, 'PAID');

INSERT INTO orders_ordered_books (order_id, ordered_books_id) VALUES
                                                                  (1, 2),
                                                                  (2, 1),
                                                                  (2, 4);