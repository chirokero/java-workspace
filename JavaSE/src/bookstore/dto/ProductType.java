package bookstore.dto;
/**
 * 상품 종류를 갖고 있는 enum */
// enum 에서는 setter가 의미가 없어. 어짜피 값을 바꿀 수 없어

public enum ProductType {
    BOOK("책"),
    ALBUM("음반"),
    EBOOK("전자책");

    private String lable;

    ProductType(String lable) {
        this.lable = lable;
    }

    public String getLable() {
        return lable;
    }
}
