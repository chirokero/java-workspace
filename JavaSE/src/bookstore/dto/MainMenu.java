/*
package bookstore.dto;

public enum MainMenu {
    ;

    public enum Mainmenu {
        ADD_PRODUCT(1, "상품 등록"),
        VIEW_ALL(2, "전체 보기"),
        SEARCH(3, "검색"),
        DELETE(4, "삭제"),
        SALES(5, "판매"),
        ADD_TEST_DATA(9, "테스트 데이터 등록"),
        EXIT(0, "종료"),
        ERROR(-999, "메뉴 에러");;


        private String name; // 메뉴 이름
        private int no; // 메뉴 번호

        MainMenu(int no, String name) {
            this.name = name;
            this.no = no;
        }

        public String getName() {
            return name;
        }

        public int getNo() {
            return no;
        }
    }

    public static MainMenu getMenuByNo (int num){
        MainMenu menu_list [] = MainMenu.values();
        for(MainMenu menu : menu_list){
            if(menu.getNo() == num)
                return menu;
        } //for

        return ERROR;
    }

}

*/
