package restaurant.service;

import restaurant.dto.Food;
import restaurant.dto.Order;
import restaurant.dto.OrderType;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

// 업무 로직 담당 (Scanner 사용, 화면 출력은 하지 않고 결과를 반환값으로 돌려준다)
public class RestaurantService {
	private static final String FILE_NAME = "food.dat"; // 메뉴 파일 이름

	private ArrayList<Food> foodList = new ArrayList<>();   // 메뉴 목록
	private ArrayList<Order> orderList = new ArrayList<>(); // 주문 목록
	private int nextOrderNo = 0;                            // 마지막으로 부여한 주문번호

	// food.dat에서 메뉴 목록을 읽는다. 파일이 없거나 읽지 못하면 빈 목록으로 시작한다.
	public String loadFoods() {
		try {
			ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME));
			foodList = (ArrayList<Food>) ois.readObject();
			ois.close();
			return FILE_NAME + "에서 메뉴 " + foodList.size() + "건을 불러왔습니다.";
		} catch (FileNotFoundException e) {
			foodList = new ArrayList<>();
			return FILE_NAME + " 파일이 없어 빈 메뉴 목록으로 시작합니다.";
		} catch (Exception e) {
			foodList = new ArrayList<>();
			return FILE_NAME + " 파일을 읽지 못해 빈 메뉴 목록으로 시작합니다.";
		}
	}

	// 메뉴 목록(ArrayList) 전체를 food.dat에 객체로 저장한다.
	public boolean saveFoods() {
		try {
			ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME));
			oos.writeObject(foodList);
			oos.close();
			return true;
		} catch (IOException e) {
			return false;
		}
	}

	// 마지막 메뉴의 번호 + 1을 메뉴번호로 부여해 등록하고, 부여한 번호를 반환한다.
	public int addFood(Food food) {
		int foodNo = 1; // 메뉴가 없으면 1번부터
		if (foodList.size() > 0) {
			Food lastFood = foodList.get(foodList.size() - 1);
			foodNo = lastFood.getFoodNo() + 1;
		}
		food.setFoodNo(foodNo);
		foodList.add(food);
		return foodNo;
	}

	public ArrayList<Food> getAllFoods() {
		return foodList;
	}

	// 메뉴번호로 메뉴를 찾는다. 없으면 null을 반환한다.
	public Food findFood(int foodNo) {
		for (Food food : foodList) {
			if (food.getFoodNo() == foodNo) {
				return food;
			}
		}
		return null;
	}

	// 주문번호(nextOrderNo + 1)를 부여해 등록하고, 부여한 번호를 반환한다.
	public int addOrder(Order order) {
		nextOrderNo++;
		order.setOrderNo(nextOrderNo);
		orderList.add(order);
		return nextOrderNo;
	}

	public ArrayList<Order> getAllOrders() {
		return orderList;
	}

	// 해당 구분(매장 또는 배달) 주문의 합계 금액
	public int getSalesTotal(OrderType type) {
		int total = 0;
		for (Order order : orderList) {
			if (order.getType() == type) {
				total += order.getTotalPrice();
			}
		}
		return total;
	}

	// 전체 주문의 합계 금액
	public int getTotalSales() {
		int total = 0;
		for (Order order : orderList) {
			total += order.getTotalPrice();
		}
		return total;
	}

	// 오늘 날짜를 "yyyy년 MM월 dd일" 형식으로 반환한다.
	public String getToday() {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy년 MM월 dd일");
		return sdf.format(new Date());
	}

	// 매출 보고서를 텍스트 파일로 출력한다. 성공하면 파일 이름, 실패하면 null을 반환한다.
	public String writeReport() {
		String fileName = "Report_" + getToday() + ".txt";
		try {
			PrintWriter pw = new PrintWriter(new FileWriter(fileName));

			pw.println("[ Restaurant 매출 보고서 ]");
			pw.println(getToday());
			pw.println();
			pw.println("--- 주문 내역 (" + orderList.size() + "건) ---");
			for (Order order : orderList) {
				pw.println(order); // 객체마다 재정의된 toString()이 호출된다
			}
			pw.println();
			pw.println("[ 매장 판매 합계 ] " + getSalesTotal(OrderType.STORE) + "원");
			pw.println("[ 배달 판매 합계 ] " + getSalesTotal(OrderType.DELIVERY) + "원");
			pw.println("[ 총 매출 합계   ] " + getTotalSales() + "원");

			pw.close();
			return fileName;
		} catch (IOException e) {
			return null;
		}
	}
}
