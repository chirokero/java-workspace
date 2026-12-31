
package chapter08.school;

/**
 * 학사관리 프로그램에서 업무 로직을 담당하는 클래스
 * - 등록
 * - 검색
 * - 삭제
 * - 전체출력
 * */
public class Manager {
    private Person p []; // 학사관리 프로그램의 VO를 저장할 저장공간
    private int index; // Person 배열에 VO객체가 저장될 다음 방 번호

    public Manager(int size){
        p = new Person[size];
    }

    /**
     * 학생, 교사, 교직원 정보를 등록
     * */
    public void addPerson(Person person){
        p[index++] = person;
    }

    /**
     * 이름으로 해당 정보를 검색
     * */
    public Person findPerson(String name){
        Person result = null;
        for(int i=0; i< index; i++){
            if(name.equals(p[i].getName())){ // p[i].getName().equals(name) 동일
                result = p[i];
            }//if
        }//for
        return result;
    }

    /**
     * 이름으로 해당 정보 삭제
     * */
    public boolean deletePerson(String name){
        boolean result = false;
        for(int i=0; i<index; i++){
            if(p[i].getName().equals(name)){
                for(int j=i; j<index; j++){
                    p[j] = p[j+1];
                }//inner for
                result = true;
                index--;
                break;
            }//if


        }//outer for
        return result;
    }

    public Person [] getAllInfo(){
        Person result [] = new Person[index];
        for(int i=0; i<index; i++){
            result[i] = p[i];
        }
        return result;
    }
}
