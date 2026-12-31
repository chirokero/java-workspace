package chapter11.school;

public enum SubMenu {
    STUDENT(1, "학생"),
    TEACHER(2, "교수"),
    EMPLOYEE(3, "직원"),
    MAIN_MENU(4, "상위메뉴"),
    INPUT_ERROR(999, "입력에러");

    private final int num;
    private final String description;

    SubMenu(int num, String description) {
        this.num = num;
        this.description = description;
    }

    public int getNum() {
        return num;
    }

    public String getDescription() {
        return description;
    }


}
