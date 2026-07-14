
CREATE TABLE profiles (
                          id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          login VARCHAR(255) NOT NULL UNIQUE,
                          password VARCHAR(255) NOT NULL,
                          role VARCHAR(50) NOT NULL
);

CREATE TABLE books (
                       id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       name VARCHAR(180) NOT NULL,
                       author VARCHAR(180) NOT NULL,
                       language VARCHAR(50) NOT NULL,
                       year_of_publishing BIGINT NOT NULL,
                       genre VARCHAR(255) NOT NULL,
                       annotation TEXT NOT NULL,
                       number_of_pages BIGINT NOT NULL,
                       rating SMALLINT NOT NULL,
                       is_new BOOLEAN NOT NULL,
                       book_image_url TEXT NOT NULL,
                       price NUMERIC(10, 2) NOT NULL,
                       quantity_in_stock BIGINT NOT NULL
);

CREATE TABLE carts (
                       id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                       profile_id BIGINT REFERENCES profiles(id) ON DELETE CASCADE
);

CREATE TABLE carts_books_in_cart (
                                     cart_id BIGINT REFERENCES carts(id) ON DELETE CASCADE,
                                     books_in_cart_id BIGINT REFERENCES books(id) ON DELETE CASCADE,
                                     PRIMARY KEY (cart_id, books_in_cart_id)
);

CREATE TABLE orders (
                        id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        profile_id BIGINT REFERENCES profiles(id) ON DELETE SET NULL,
                        status VARCHAR(50) NOT NULL -- Matches OrderStatus Enum
);

CREATE TABLE orders_ordered_books (
                                      order_id BIGINT REFERENCES orders(id) ON DELETE CASCADE,
                                      ordered_books_id BIGINT REFERENCES books(id) ON DELETE CASCADE,
                                      PRIMARY KEY (order_id, ordered_books_id)
);