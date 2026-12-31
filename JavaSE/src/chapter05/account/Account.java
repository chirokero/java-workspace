package chapter05.account;

/**
 * 계좌 정보를 관리하는 클래스
 * */
public class Account {
    private String accNo; // 계좌번호
    private Customer owner; // 계좌 소유주 정보
    private long balance; // 잔고

    public Account(String accNo, Customer owner, long balance) {
        this.accNo = accNo;
        this.owner = owner;
        this.balance = balance;
    }

    public Account(String accNo, Customer owner) {
        this(accNo, owner, 0);
    }

    public String getAccNo() {
        return accNo;
    }

    public Customer getOwner() {
        return owner;
    }

    public long getbalance() {
        return balance;
    }

    /**
     * 입금 처리
     * @param amount 입금 금액
     * */
    public void deposit(long amount){
        balance += amount;
    }

    /**
     * 출금 처리
     * @param amount 출금 금액
     * @return 출금을 성공하면 true, 실패하면 false를 반환
     * */
    public boolean withdraw(long amount){
        boolean result = false;
        if(balance >= amount){
            balance -= amount;
            result = true;
        }
        return result;
    }

    /**
     * 이체 처리
     * @param amount 이체 긍맥
     * @param target 이체 받을 상대방 계좌 정보
     * @return 이체를 성공하면 true, 실패하면 false 를 반환한다.
     * */
    public boolean transfer(long amount, Account target){
    boolean result = false;
    if(balance >= amount){
        balance -= amount;
        target.deposit(amount);
        result = true;

    }//if
    return result;
    }

    public String getAccountInfo(){
        return String.format("소유주:%s, 계좌번호:%s, 잔고￦%d원",owner.getName() ,accNo, balance);
    }

    public void getBalance() {
    }
}