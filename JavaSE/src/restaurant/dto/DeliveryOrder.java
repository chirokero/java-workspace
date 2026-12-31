package restaurant.dto;
import java.util.LinkedHashMap;
import java.util.Map;

// 배달 주문 (Order 상속, 전화번호와 주소 추가)
public class DeliveryOrder extends Order {
	private String buyerPhone;   // 주문자 전화번호
	private String buyerAddress; // 주문자 주소

	public DeliveryOrder() {
		super(OrderType.DELIVERY, new LinkedHashMap<>());
	}

	public DeliveryOrder(String buyerPhone, String buyerAddress, Map<Food, Integer> orderedFoods) {
		super(OrderType.DELIVERY, orderedFoods); // 부모 생성자에 주문 구분(DELIVERY)을 넘긴다
		this.buyerPhone = buyerPhone;
		this.buyerAddress = buyerAddress;
	}

	// 부모의 toString() 뒤에 전화번호와 주소를 붙인다
	@Override
	public String toString() {
		return super.toString() + ", 전화번호: " + buyerPhone + ", 주소: " + buyerAddress;
	}
	public String getBuyerPhone() {
		return buyerPhone;
	}
	public void setBuyerPhone(String buyerPhone) {
		this.buyerPhone = buyerPhone;
	}
	public String getBuyerAddress() {
		return buyerAddress;
	}
	public void setBuyerAddress(String buyerAddress) {
		this.buyerAddress = buyerAddress;
	}
}
