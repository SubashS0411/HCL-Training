package Day1;

import java.util.Scanner;

public class GradingSystem {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int mark=sc.nextInt();
            if (mark >= 90 && mark <= 100) {
            System.out.println("O");
        } else if (mark >= 80 && mark < 90) {
            System.out.println("A");
        } else if (mark >= 70 && mark < 80) {
            System.out.println("B");
        } else if (mark >= 60 && mark < 70) {
            System.out.println("C");
        } else if (mark >= 0 && mark < 60) {
            System.out.println("F");
        } else {
            System.out.println("Invalid mark");

        }
    }
}
