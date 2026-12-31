package chapter12.collection;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorTest {
    public static void main(String[] args) {
        ArrayList<Book> library = new ArrayList<>();

        library.add(new Book("태백산맥", "조정래"));
        library.add(new Book("데미안", "헤르만 헤세"));
        library.add(new Book("토지", "박경리"));

        Iterator<Book> i = library.iterator();
        while (i.hasNext()) {
            Book b = i.next();
            b.showBookInfo();

        } //while
    }
}