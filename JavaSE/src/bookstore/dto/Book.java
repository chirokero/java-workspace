package bookstore.dto;

public class Book extends Product {
    private int pages; // 페이지 수

    public Book(String title, String author, int price, int pages) {
        super(ProductType.BOOK, title, author, price);
        this.pages = pages;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }


    @Override
    public String toString(){
        return super.toString() + String.format(", 페이지: ^,d쪽", pages);
    }
}
