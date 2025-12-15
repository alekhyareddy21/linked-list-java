package linkedlist;
import java.util.*;

public class linked {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<String>();

        list.addFirst("a");
        list.addFirst("is");
        System.out.println(list);

        list.addFirst("this");
        list.add("list");
        System.out.println(list);

        System.out.println(list.size());

        for(int i=0; i<list.size(); i++) {
            System.out.println(list.get(i)+" -> ");
        }

        System.out.println("null");

        list.remove(3);
        System.err.println(list);
        
    }
    
}
