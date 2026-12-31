package bookstore.dto;

public class EBook extends Product{
    private String fileFormat; // 파일 포맷 (PDF, EPUB 등)



    public EBook(String title, String author, int price, int pages) {
        super(ProductType.EBOOK, title, author, price);
        this.fileFormat = fileFormat;
    }

    public String getFileFormat() {
        return fileFormat;
    }

    public void setFileFormat(String fileFormat) {
        this.fileFormat = fileFormat;
    }


    @Override
    public String toString(){
        return super.toString() + String.format(", 파일포맷: %s", fileFormat);
    }


}
