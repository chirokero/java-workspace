//package chapter11.school;
//
//import java.util.Scanner;
//
//public class SchoolTest {
//    private Manager m = new Manager(50);
//
//    public static void main(String[] args) {
//        SchoolTest st = new SchoolTest();
//        Scanner input = new Scanner(System.in);
//
//        while(true){
//            st.printMainMenu();
//            int no = input.nextInt();
//            MainMenu selectedMenu = MainMenu.findNum(no);
//            switch (selectedMenu){
//                case CREATE -> st.makePerson();
//                case SEARCH -> {
//
//                }//case 2 (검색)
//                case DELETE -> {
//
//                }//case 3 (삭제)
//                case PRINT_ALL -> {
//                    Person person [] = st.m.getAllInfo();
//                    for(Person p : person){
//                        System.out.println(p.getInfo());
//                    }//for
//                }//case 4 (전체 출력)
//                case EXIT -> System.exit(0);
//            }//switch
//        }//while
//    }
//
//    private void printMainMenu(){
//        System.out.println("=========== Menu 선택 ===========");
//        System.out.println("1. 등록");
//        System.out.println("2. 찾기");
//        System.out.println("3. 삭제");
//        System.out.println("4. 전체출력");
//        System.out.println("5. 종료");
//        System.out.print("번호를 선택하세요: ");
//    }
//
//    private void printSubMenu(){
//        System.out.println("=========== Person 선택 ===========");
//        System.out.println("1. 학생");
//        System.out.println("2. 교사");
//        System.out.println("3. 직원");
//        System.out.println("4. 상위메뉴");
//        System.out.print("번호를 선택하세요: ");
//    }
//
//    // 등록 메뉴를 처리하는 메서드
////    private void makePerson(){
////        Scanner input = new Scanner(System.in);
////        while(true){
////            printSubMenu();
////            int no = input.nextInt();
////            SubMenu // 이거 왜그런건지모르겟삼
////            switch (no){
////                case  -> { //
////                    System.out.print("이름: ");
////                    String name = input.next();
////                    System.out.print("나이: ");
////                    int age = input.nextInt();
////                    System.out.print("학번: ");
////                    int stdNo = input.nextInt();
////                    Student s = new Student(name, age, stdNo);
////                    m.addPerson(s);
////                }//case 1 (학생 등록)
////                case 2 -> {
////                    System.out.print("이름: ");
////                    String name = input.next();
////                    System.out.print("나이: ");
////                    int age = input.nextInt();
////                    System.out.print("과목: ");
////                    String subject = input.next();
////                    Teacher t = new Teacher(name, age, subject);
////                    m.addPerson(t);
////                }// case 2 (교사 등록)
////                case 3 -> {
////                    System.out.print("이름: ");
////                    String name = input.next();
////                    System.out.print("나이: ");
////                    int age = input.nextInt();
////                    System.out.print("부서: ");
////                    String dept = input.next();
////                    Employee e = new Employee(name, age, dept);
////                    m.addPerson(e);
////                }// case 3 (교직원 등록)
////                case -> {
////                    Person person [] = m.getAllInfo();
////                    for (Person p : person){
////                        System.out.println(p.getInfo());
////                    }
////                    return; //현재 메서드 실행을 종료
////                }// case 4 (상위 메뉴)
////            }//switch
////        }//while
////    }//makePerson
////
////}