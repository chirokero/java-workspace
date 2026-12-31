package restaurant.dto;

import java.io.Serializable;

// 메뉴 정보 (파일에 객체로 저장하기 위해 Serializable 구현)
public class Food implements Serializable {
	private static final long serialVersionUID = 1L;

	private int foodNo;      // 메뉴번호 (등록할 때 Service가 부여)
	private String foodName; // 메뉴명
	private int price;       // 가격

	public Food() {
	}

	public Food(String foodName, int price) {
		this.foodName = foodName;
		this.price = price;
	}

	// 예) 1. 립아이 스테이크, 40800원
	@Override
	public String toString() {
		return foodNo + ". " + foodName + ", " + price + "원";
	}
	public int getFoodNo() {
		return foodNo;
	}
	public void setFoodNo(int foodNo) {
		this.foodNo = foodNo;
	}
	public String getFoodName() {
		return foodName;
	}
	public void setFoodName(String foodName) {
		this.foodName = foodName;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
}
