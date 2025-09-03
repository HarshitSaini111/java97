package UNIT_3;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedList1 {
    public static void main(String[] args) {
        LinkedList<String> ll =new LinkedList<>();
        ll.add("First");
        ll.add("second");
        ll.add("third");
        Iterator itr = ll.descendingIterator();
        while(itr.hasNext())
            System.out.println(itr.next());
        ll.remove("third");
        ll.addFirst("zero");
        ll.addLast("fifth");
        System.out.println(ll);
    }
}
