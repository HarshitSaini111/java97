package UNIT_1;

import java.util.Scanner;
public class StudentClass {
    public static class Student{    // known as a class
        String name;
        int roll_no;
        double percent;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);// Scanner is inbuild class
        int z = sc.nextInt();
        Student x = new Student();   //    object of a class
        x.name = "harshit";
        x.roll_no = 24;
        x.percent = 95.4;
        System.out.println(x.name);


        Student y = new Student();  // object
        y.name = "arjun";
        y.roll_no = 10;
        y.percent = 98.2;
        System.out.println(y.name);

    }
}
