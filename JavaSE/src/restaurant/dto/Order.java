package restaurant.dto;

import java.util.LinkedHashMap;
import java.util.Map;

// 주문 정보의 공통 부모 (추상 클래스라서 직접 객체를 만들지 않는다)
public abstract class Order {
	private int orderNo;                   // 주문번호 (등록할 때 Service가 부여)
	private OrderType type;                // 주문 구분 (STORE, DELIVERY)
	private Map<Food, Integer> orderedFoods; // 주문한 메뉴(key)와 수량(value)

	public Order() {
		this.orderedFoods = new LinkedHashMap<>();
	}

	public Order(OrderType type, Map<Food, Integer> orderedFoods) {
		this.type = type;
		this.orderedFoods = orderedFoods;
	}

	// 주문 합계 금액 = (메뉴 가격 × 수량)의 합
	public int getTotalPrice() {
		int total = 0;
		for (Map.Entry<Food, Integer> entry : orderedFoods.entrySet()) {
			Food food = entry.getKey();
			int count = entry.getValue();
			total += food.getPrice() * count;
		}
		return total;
	}

	// 예) 주문번호(1번) [매장] 스파이시 오일 파스타 19800원 3개 / 갈릭 스테이크 39900원 1개 (합계 99300원)
	@Override
	public String toString() {
		String foods = "";
		for (Map.Entry<Food, Integer> entry : orderedFoods.entrySet()) {
			Food food = entry.getKey();
			int count = entry.getValue();

			if (!foods.equals("")) { // 두 번째 메뉴부터는 앞에 " / "를 붙인다
				foods += " / ";
			}
			foods += food.getFoodName() + " " + food.getPrice() + "원 " + count + "개";
		}
		return "주문번호(" + orderNo + "번) [" + type.getLabel() + "] " + foods
				+ " (합계 " + getTotalPrice() + "원)";
	}

	public int getOrderNo() {
		return orderNo;
	}

	public void setOrderNo(int orderNo) {
		this.orderNo = orderNo;
	}

	public OrderType getType() {
		return type;
	}

	public void setType(OrderType type) {
		this.type = type;
	}

	public Map<Food, Integer> getOrderedFoods() {
		return orderedFoods;
	}

	public void setOrderedFoods(Map<Food, Integer> orderedFoods) {
		this.orderedFoods = orderedFoods;
	}
}
