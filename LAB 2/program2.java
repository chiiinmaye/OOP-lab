class Book {
    int id;
    String title;
    int price;
    String author;

    static int tot = 0;

    Book(int id, String title, String author, int price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
        tot++;
    }

    void display() {
        System.out.println("Book id: " + id);
        System.out.println("Book Title: " + title);
        System.out.println("Book author: " + author);
        System.out.println("Book Price: " + price);
    }

    void search(int bid, String btitle) {
        if (id == bid && title.equalsIgnoreCase(btitle)) {
            System.out.println("Book found");
        } else {
            System.out.println("Book not found");
        }
    }

    Book costliest(Book b) {
        if (price > b.price) {
            return this;
        } else {
            return b;
        }
    }
}

class demo {
    public static void main(String[] args) {

        Book b1 = new Book(1, "Game of Thrones", "Tolkien", 5000);
        Book b2 = new Book(2, "Hobbit", "Tolkien", 500);
        Book b3 = new Book(3, "Java", "James", 1500);

        b1.search(501, "Java");

        Book res = b1.costliest(b2);
        res = res.costliest(b3);

        res.display();

        System.out.println("Total books: " + Book.tot);
        System.out.println("Chinmaye R 1WN25CS055");
    }
}
