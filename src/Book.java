public class Book {
    public int maxPages = 500;
    public String title;
    public int releaseYear;
    public String author;
    public int pages;

    public Book(String title, int releaseYear, String author, int pages) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.author = author;
        this.pages = pages;

    }
    public boolean isBig() {
        return pages >= maxPages;
            //System.out.println("The book has a lot of pages, more than 500");
    }
    public boolean matches(String word) {
        return title.contains(word) || author.contains(word);
    }
    public int estimatetPrice() {
        int price = pages * 3;
        return Math.max(price, 250);
    }
    public String toString() {
        return "Book: / " + title + " / " + "by " + author
                + " (" +releaseYear + "), " + pages + " pages";
    }
        // return pages >= maxPages;
}
//    public boolean matches(String word) {
//        return
//    }
