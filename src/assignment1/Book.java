package assignment1;

public class Book {
    private String title;
    private double price;
    private boolean available;

    private static int totalBooks = 0;

    public Book() {
        this("Unknown", 0.0, true);
    }

    public Book(String title, double price, boolean available) {
        this.title = title;
        setPrice(price);
        this.available = available;
        totalBooks++;
    }

    public String getTitle() { return title; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available; }

    public void setTitle(String title) { this.title = title; }
    public void setAvailable(boolean available) { this.available = available; }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Error: price cannot be negative.");
        }
    }

    public double getDiscountedPrice(double percent) {
        if (percent < 0 || percent > 100) {
            return price;
        }
        return price - price * percent / 100;
    }

    public boolean borrow() {
        if (available) {
            available = false;
            return true;
        }
        return false;
    }

    public static int getTotalBooks() {
        return totalBooks;
    }
}