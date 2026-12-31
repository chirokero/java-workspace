package restaurant.dto;

// 주문 구분 (매장 / 배달)
public enum OrderType {
	STORE("매장"),
	DELIVERY("배달");

	private String label; // 화면에 보여줄 이름

	private OrderType(String label) {
		this.label = label;
	}

	public String getLabel() {
		return label;
	}
}
