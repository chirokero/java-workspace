/*
package service;

import bookstore.dto.Product;

import java.io.*;
import java.util.ArrayList;

*/
/**
 * 상품 관리 서비스 클래스 (비즈니스 로직)
 * - 상품 목록을 ArrayList로 보관하고 등록/조회/검색/삭제/판매 기능을
 * 제공한다.
 * 또한, 프로그램 시작 시, 파일 (book.dat)에서 상품 목록을 읽고, 종료시 파일에 저장한다.
 *//*


public class ProductService {
    private static final String FILE_NAME = "book.dat";
    private ArrayList<Product> list = new ArrayList<>(); // 상품 저장소
    private int nextNo = 0; // 마지막으로 등록된 상품번호(상품 등록 시 1씩 자동 증가)


    */
/**
     * book.dat 파일에서 상품 목록을 읽기
     * @return 파일 읽기 결과를 문자열로 반환
     * *//*


    public String loadFromFile(){
        try(ObjectOutputStream ois = new ObjectOutputStream(new FileInputStream(FILE_NAME))) {
           list =  (ArrayList<Product>)ois.readObject();
           nextNo = list.getLast()
        } catch (FileNotFoundException e) {
        } catch (IOException | ClassCastException e) {
        }
    }


    */
/**
     * book.dat 파일에 상품 목록을 저장 (리스트 전체 객체를 저장)
     * @return 저장을 성공하면 true, 실패하면 false를 반환
     * *//*


    public boolean saveToFile(){
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
oos.writeObject(list);
        return true;
        } catch (IOException e) {
            return false;

        } //catch

    }
}
*/
