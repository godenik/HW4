import java.util.Scanner;

public class Main{

    public static void main(String[] args) {
     //Scanner scanner = new Scanner(System.in);
        Book book1 = new Book("Robinson Crusoe", 1719,
                "Daniel Defoe", 256);
        Book book2 = new Book("War and Peace", 1869,
                "Leo Tolstoy", 1225);
        System.out.println(book1);
        if (book1.isBig()) {
            System.out.println("The book is big, more than 500 pages");
        } else {
            System.out.println("The Book is not big, " + book1.pages + " pages");
        }
        System.out.println("Marches: Robinson - " + book1.matches("Robinson"));
        System.out.println("Marches: Daniel - " + book1.matches("Daniel"));
        System.out.println("Estimate price: " + book1.estimatetPrice());

        System.out.println();

        System.out.println(book2);
        if (book2.isBig()) {
            System.out.println("The book is big, more than 500 pages");
        } else {
            System.out.println("The Book is not big, " + book1.pages + " pages");
        }
        System.out.println("Marches: War - " + book2.matches("War"));
        System.out.println("Marches: Leo - " + book2.matches("Leo"));
        System.out.println("Estimate price: " + book2.estimatetPrice());

    }
}