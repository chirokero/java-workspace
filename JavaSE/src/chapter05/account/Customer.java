package chapter05.account;

/**
 * 은행의 고객 정보를 관린하는 클래스
 * */
public class Customer {
    private String name; //이름
    private String jumin; // 주민등록번호
    private String address; //주소

    public Customer(String name, String jumin, String address) {
        this.name = name;
        this.jumin = jumin;
        this.address = address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getJumin() {
        return jumin;
    }

    public String getAddress() {
        return address;
    }

    /**
     * 고객 정보를 반환한다.
     * @return 고객 정보를 지정된 포맷 문자열로 반환한다.
     * */
    public String getCustomerInfo(){
        return String.format("이름:%s, 주민번호:%s, 주소:%s", name, jumin, address);
    }
}