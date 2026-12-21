package assignment1;

public class Member {
    private String name;
    private int age;
    private int borrowedCount;

    public Member() {
        this("Unknown", 18, 0);
    }

    public Member(String name, int age, int borrowedCount) {
        this.name = name;
        setAge(age);
        setBorrowedCount(borrowedCount);
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public int getBorrowedCount() { return borrowedCount; }

    public void setName(String name) { this.name = name; }

    public void setAge(int age) {
        if (age >= 5 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Error: invalid age.");
        }
    }

    public void setBorrowedCount(int borrowedCount) {
        if (borrowedCount >= 0 && borrowedCount <= 3) {
            this.borrowedCount = borrowedCount;
        } else {
            System.out.println("Error: invalid number of books.");
        }
    }

    public boolean canBorrow() {
        return borrowedCount < 3;
    }

    public boolean borrowBook(Book book) {
        if (canBorrow() && book.borrow()) {
            borrowedCount++;
            return true;
        }
        return false;
    }
}