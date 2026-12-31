//package restaurant.ui;
//
//import restaurant.dto.*;
//import restaurant.service.RestaurantService;
//
//import java.util.ArrayList;
//import java.util.LinkedHashMap;
//import java.util.Map;
//import java.util.Scanner;
//
//// 프로그램 시작점과 사용자 화면 (입력과 출력 담당)
//public class RestaurantMain {
//	private Scanner sc = new Scanner(System.in);                // 키보드 입력 (하나만 생성)
//	private RestaurantService service = new RestaurantService(); // 업무 처리 담당
//
//	public static void main(String[] args) {
//		RestaurantMain main = new RestaurantMain();
//		main.run();
//	}
//
//	// 메뉴를 불러온 뒤 메인 메뉴를 반복 출력하고 선택한 기능을 실행한다.
//	public void run() {
//		System.out.println(service.loadFoods());
//
//		while (true) {
//			printMenu();
//			int menu = readInt();
//
//			if (menu == 1) {
//				registerFood();
//			} else if (menu == 2) {
//				showFoods();
//			} else if (menu == 3) {
//				order();
//			} else if (menu == 4) {
//				showOrders();
//			} else if (menu == 5) {
//				showSales();
//			} else if (menu == 0) {
//				exit();
//				break; // 반복 종료 → 프로그램 끝
//			} else {
//				System.out.println("잘못된 메뉴 번호입니다. 다시 선택하세요.");
//			}
//		}
//	}
//
//	private void printMenu() {
//		System.out.println();
//		System.out.println("====== Restaurant 매출 관리 ======");
//		System.out.println(" 1. 메뉴 등록");
//		System.out.println(" 2. 메뉴 조회");
//		System.out.println(" 3. 주문");
//		System.out.println(" 4. 전체 주문 보기");
//		System.out.println(" 5. 매출 현황");
//		System.out.println(" 0. 정산 및 종료");
//		System.out.println("==================================");
//		System.out.print("메뉴 선택 > ");
//	}
//
//	// 한 줄을 입력받아 정수로 바꾼다. 숫자가 아니면 안내 후 다시 입력받는다.
//	private int readInt() {
//		while (true) {
//			String line = sc.nextLine();
//			try {
//				return Integer.parseInt(line.trim());
//			} catch (NumberFormatException e) {
//				System.out.print("숫자를 입력하세요. 다시 입력 > ");
//			}
//		}
//	}
//
//	// 1. 메뉴 등록
//	private void registerFood() {
//		System.out.println();
//		System.out.println("--- 메뉴 등록 ---");
//
//		System.out.print("메뉴명 : ");
//		String foodName = sc.nextLine().trim();
//		if (foodName.equals("")) {
//			System.out.println("메뉴명을 입력해야 합니다.");
//			return;
//		}
//
//		System.out.print("가격 : ");
//		int price = readInt();
//		if (price <= 0) {
//			System.out.println("가격은 1원 이상이어야 합니다.");
//			return;
//		}
//
//		int foodNo = service.addFood(new Food(foodName, price));
//		System.out.println("등록되었습니다. (메뉴번호: " + foodNo + ")");
//	}
//
//	// 2. 메뉴 조회
//	private void showFoods() {
//		System.out.println();
//		System.out.println("--- 메뉴 목록 ---");
//		if (!printFoodList()) {
//			System.out.println("등록된 메뉴가 없습니다.");
//		}
//	}
//
//	// 메뉴 목록을 출력한다. 메뉴가 없으면 false를 반환한다.
//	private boolean printFoodList() {
//		ArrayList<Food> foodList = service.getAllFoods();
//		if (foodList.size() == 0) {
//			return false;
//		}
//		for (Food food : foodList) {
//			System.out.println(food);
//		}
//		return true;
//	}
//
//	// 3. 주문
//	private void order() {
//		System.out.println();
//		System.out.println("--- 주문 ---");
//
//		if (service.getAllFoods().size() == 0) {
//			System.out.println("등록된 메뉴가 없어 주문할 수 없습니다. 먼저 메뉴를 등록하세요.");
//			return;
//		}
//
//		// 주문 구분 목록은 OrderType의 values()로 출력한다.
//		OrderType[] types = OrderType.values();
//		for (int i = 0; i < types.length; i++) {
//			System.out.println(" " + (i + 1) + ". " + types[i].getLabel() + " 주문");
//		}
//		System.out.print("선택 > ");
//		int choice = readInt();
//		if (choice != 1 && choice != 2) {
//			System.out.println("잘못된 선택입니다.");
//			return;
//		}
//
//		System.out.println();
//		System.out.println("--- 주문 가능 메뉴 ---");
//		printFoodList();
//		System.out.println();
//
//		// 매장 주문은 테이블 번호, 배달 주문은 전화번호와 주소를 먼저 입력받는다.
//		int tableNo = 0;
//		String phone = "";
//		String address = "";
//		if (choice == 1) {
//			System.out.print("테이블 번호 : ");
//			tableNo = readInt();
//		} else {
//			System.out.print("전화번호 : ");
//			phone = sc.nextLine().trim();
//			System.out.print("주소 : ");
//			address = sc.nextLine().trim();
//		}
//
//		Map<Food, Integer> orderedFoods = new LinkedHashMap<>();
//		inputFoods(orderedFoods);
//
//		if (orderedFoods.size() == 0) {
//			System.out.println("주문한 메뉴가 없어 주문이 취소되었습니다.");
//			return;
//		}
//
//		// 부모 타입(Order) 변수로 자식 객체를 참조한다 (다형성)
//		Order order;
//		if (choice == 1) {
//			order = new StoreOrder(tableNo, orderedFoods);
//		} else {
//			order = new DeliveryOrder(phone, address, orderedFoods);
//		}
//		service.addOrder(order);
//
//		System.out.println();
//		System.out.println("주문이 완료되었습니다.");
//		System.out.println(order);
//	}
//
//	// 메뉴번호와 수량을 반복 입력받아 Map에 담는다. 메뉴번호 없이 Enter를 치면 끝낸다.
//	private void inputFoods(Map<Food, Integer> orderedFoods) {
//		while (true) {
//			System.out.print("메뉴번호 (입력이 끝나면 Enter) : ");
//			String line = sc.nextLine().trim();
//			if (line.equals("")) {
//				break; // 입력 끝
//			}
//
//			int foodNo;
//			try {
//				foodNo = Integer.parseInt(line);
//			} catch (NumberFormatException e) {
//				System.out.println("숫자를 입력하세요.");
//				continue;
//			}
//
//			Food food = service.findFood(foodNo);
//			if (food == null) {
//				System.out.println("없는 메뉴번호입니다.");
//				continue;
//			}
//
//			System.out.print("수량 : ");
//			int count = readInt();
//			if (count <= 0) {
//				System.out.println("수량은 1 이상이어야 합니다.");
//				continue;
//			}
//
//			if (orderedFoods.containsKey(food)) {
//				System.out.println("이미 주문한 메뉴입니다. 수량을 " + count + "개로 변경합니다.");
//			}
//			orderedFoods.put(food, count); // 같은 key로 put하면 수량이 새 값으로 바뀐다
//		}
//	}
//
//	// 4. 전체 주문 보기
//	private void showOrders() {
//		System.out.println();
//		System.out.println("--- 전체 주문 ---");
//
//		ArrayList<Order> orderList = service.getAllOrders();
//		if (orderList.size() == 0) {
//			System.out.println("주문 내역이 없습니다.");
//			return;
//		}
//		for (Order order : orderList) {
//			System.out.println(order); // 객체마다 재정의된 toString()이 호출된다 (다형성)
//		}
//		System.out.println("총 " + orderList.size() + "건");
//	}
//
//	// 5. 매출 현황
//	private void showSales() {
//		System.out.println();
//		System.out.println("--- 매출 현황 ---");
//		System.out.println("매장 판매 합계 : " + service.getSalesTotal(OrderType.STORE) + "원");
//		System.out.println("배달 판매 합계 : " + service.getSalesTotal(OrderType.DELIVERY) + "원");
//		System.out.println("총 매출 합계   : " + service.getTotalSales() + "원");
//	}
//
//	// 0. 정산 및 종료 (보고서 출력, 메뉴 저장)
//	private void exit() {
//		String fileName = service.writeReport();
//		if (fileName != null) {
//			System.out.println("매출 보고서를 " + fileName + " 파일로 저장했습니다.");
//		} else {
//			System.out.println("매출 보고서를 저장하지 못했습니다.");
//		}
//
//		if (service.saveFoods()) {
//			System.out.println("메뉴 목록을 파일에 저장했습니다.");
//		} else {
//			System.out.println("메뉴 목록을 저장하지 못했습니다.");
//		}
//
//		System.out.println("프로그램을 종료합니다.");
//		sc.close();
//	}
//}
