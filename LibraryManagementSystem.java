abstract class LibraryItem {
    protected String title;
    protected int id;
    protected boolean issued;

    LibraryItem(String title, int id) {
        this.title = title;
        this.id = id;
    }

    abstract int calculateFine(int days);

    void displayInfo() {
        System.out.println(title + " " + id);
    }
}

interface Issuable {
    void issueItem();
    void returnItem();
}

class Book extends LibraryItem implements Issuable {
    Book(String title, int id) {
        super(title, id);
    }

    int calculateFine(int days) {
        return days * 5;
    }

    public void issueItem() {
        issued = true;
    }

    public void returnItem() {
        issued = false;
    }

    public String toString() {
        return title + " (Book)";
    }
}

class Magazine extends LibraryItem implements Issuable {
    Magazine(String title, int id) {
        super(title, id);
    }

    int calculateFine(int days) {
        return days * 2;
    }

    public void issueItem() {
        issued = true;
    }

    public void returnItem() {
        issued = false;
    }

    public String toString() {
        return title + " (Magazine)";
    }
}

class LibraryManagementSystem {
    public static void main(String[] args) {

        LibraryItem[] items = {
            new Book("Java Programming", 1),
            new Magazine("National Geographic", 2),
            new Book("Clean Code", 3),
            new Magazine("Time Magazine", 4)
        };

        int[] days = {4, 4, 2, 2};

        for (int i = 0; i < items.length; i++)
            System.out.println("Item : " + items[i] +
                " | Fine : Rs." + items[i].calculateFine(days[i]));
    }
}
