package UNIT_3;

import java.util.ArrayList;

public class ArrayList1 {
    public static void main(String[] args) {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(12);
        al.add(3);
        al.add(34);
        al.add(54);
        System.out.println(al);
        for(int all:al){
            System.out.print(all+" ");
        }
    }
}
