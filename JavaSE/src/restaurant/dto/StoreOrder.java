package restaurant.dto;

import java.util.LinkedHashMap;
import java.util.Map;

// 매장 주문 (Order 상속, 테이블 번호 추가)
public class StoreOrder extends Order {
	private int tableNo; // 테이블 번호

	public StoreOrder() {
		super(OrderType.STORE, new LinkedHashMap<>());
	}

	public StoreOrder(int tableNo, Map<Food, Integer> orderedFoods) {
		super(OrderType.STORE, orderedFoods); // 부모 생성자에 주문 구분(STORE)을 넘긴다
		this.tableNo = tableNo;
	}

	// 부모의 toString() 뒤에 테이블 번호를 붙인다
	@Override
	public String toString() {
		return super.toString() + ", 테이블 번호: " + tableNo;
	}

	public int getTableNo() {
		return tableNo;
	}

	public void setTableNo(int tableNo) {
		this.tableNo = tableNo;
	}
}
