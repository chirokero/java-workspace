//package chapter11.school;
//
//import chapter02.Main;
//
//public enum MainMenu {
//    CREATE(1, "등록"),
//    SEARCH(2, "찾기"),
//    DELETE(3, "삭제"),
//    PRINT_ALL(4, "전체출력"),
//    EXIT(5, "종료"),
//
//    INPUT_ERROR(999, "입력에러");
//
//    private final int num; // 메뉴 번호
//    private final String description; // 메뉴 제목
//
//    MainMenu(int num, String description) {
//        this.num = num;
//        this.description = description;
//    }
//
//    public static MainMenu findNum(int num) {
//
//        for (MainMenu menu : MainMenu.values()) // 상수 목록을 배열로 가져옴{
//            if (menu.num == num)// 매개변수로 전달받은 메뉴 번호에 해당하는 MainMenu 상수를 찾아서 반환한다.
//                return menu;
//    }
//    return INPUT_ERROR
//
//
//    public int getNum() {
//        return num;
//    }
//
//    public String getDescription() {
//        return description;
//    }
//    public static SubMenu fineNum(int num){
//        for (SubMenu menu : SubMenu.values()) {
//            if (menu.num == num)
//                return menu;
//        }
//        return INPUT_ERROR;
//    }
//}
//
