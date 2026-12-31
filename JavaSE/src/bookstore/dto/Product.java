package bookstore.dto;

public abstract class Product { // 추상화
    private int no; // 상품 번호
    private ProductType type; // 상품의 종류를 구분하는 상수
    private String title; // 상품 제목(이름)
    private String author; // 저자 (음반은 아티스트)
    private int price; // 가격(원)
    private int salesCount; // 누적 판매 수량


    public Product(ProductType type, String title, String author, int price) {
        this.type = type;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public int getNo() {
        return no;
    }

    public void setNo(int no) {
        this.no = no;
    }

    public ProductType getType() {
        return type;
    }

    public void setType(ProductType type) {
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getSalesCount() {
        return salesCount;
    }

    public void setSalesCount(int salesCount) {
        this.salesCount = salesCount;
    }

    @Override
    public String toString(){
        return String.format("%d. [%s] 제목:%s, 저자:%s, 가격:%,d, 판매수량:%d",no,type.getLable(), title, author, price, salesCount);
    }

}
