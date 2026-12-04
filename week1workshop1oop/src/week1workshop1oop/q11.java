package week1workshop1oop;

public class q11 {

    static class Book {

        String title;
        String author;
        int year;

        Book(String title, String author, int year) {
            this.title = title;
            this.author = author;
            this.year = year;
        }

        @Override
        public String toString() {
            return "Book Title: " + title +
                   ", Author: " + author +
                   ", Year: " + year;
        }
    }

    public static void main(String[] args) {

        Book b = new Book("Java Programming", "James Gosling", 1995);

        System.out.println(b);
    }
}