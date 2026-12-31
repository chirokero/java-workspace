package chapter07.array;

public class ArrayCopy {
    public static void main(String[] args) {
        int [] array1 = {10, 20, 30, 40, 50};
        int [] array2 = {1, 2, 3, 4, 5};

//        array1 = 어디서 가져올 건지?  / srcPos = destPos1 어디에 넣을거냐? 몇개를?
        System.arraycopy(array1, 0, array2,1, 4);
        for (int i : array2) {
            System.out.println(i);
        } //for
    } //main
}
