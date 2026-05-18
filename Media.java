 class Media {
        String title;
        int year;

        Media(String title, int year) {
            this.title = title;
            this.year = year;
        }

        void getInfo() {
            System.out.println("Ad: " + title + ", İl: " + year);
        }
    }

    class Book extends Media {
        String author;

        Book(String title, int year, String author) {
            super(title, year);
            this.author = author;
        }

        @Override
        void getInfo() {
            super.getInfo(); // ana klassın məlumatları
            System.out.println("Müəllif: " + author);
        }
    }

    class Movie extends Media {
        String director;

        Movie(String title, int year, String director) {
            super(title, year);
            this.director = director;
        }

        @Override
        void getInfo() {
            super.getInfo();
            System.out.println("Rejissor: " + director);
            System.out.println("---");
        }
    }

    class Library {
        public static void main(String[] args) {
            Book book = new Book("Dədə Qorqud", 1300, "Naməlum");
            Movie movie = new Movie("Intersteller", 2014, "Nolan");

            book.getInfo();
            System.out.println("---");
            movie.getInfo();
        }
    }

