INSERT INTO books (
    name, author, language, year, genre, annotation, pages, rating, is_new, url_image, price, amount
) VALUES
      (
          'The Great Gatsby', 'F. Scott Fitzgerald', 'en', 1925, 1,
          'A story of the mysterious millionaire Jay Gatsby and his obsession with Daisy Buchanan.',
          180, 5, false, 'https://example.com', 15.99, 120
      ),
      (
          'One Hundred Years of Solitude', 'Gabriel García Márquez', 'es', 1967, 1,
          'The multi-generational story of the Buendía family, whose patriarch founds the town of Macondo.',
          417, 5, false, 'https://example.com', 22.50, 85
      ),
      (
          'Neuromancer', 'William Gibson', 'en', 1984, 2,
          'A matrix-hacking washed-up computer hacker is hired for one last ultimate job.',
          271, 4, false, 'https://example.com', 12.95, 40
      ),
      (
          'The Silent Patient', 'Alex Michaelides', 'en', 2019, 3,
          'A shocking psychological thriller about a woman’s act of violence against her husband.',
          336, 4, false, 'https://example.com', 14.00, 210
      ),
      (
          'Atomic Habits', 'James Clear', 'en', 2018, 4,
          'An easy and proven way to build good habits and break bad ones.',
          320, 5, true, 'https://example.com', 18.20, 350
      ),
      (
          'Crime and Punishment', 'Fyodor Dostoevsky', 'ru', 1866, 1,
          'The mental anguish and moral dilemmas of Rodion Raskolnikov, an impoverished ex-student.',
          545, 5, false, 'https://example.com', 10.50, 65
      );
