package Day2;

import java.util.Scanner;

public class ChapterTwoExercise {
    public static void main(String[] args) {
//1. Write a program that prints your name 100 times

//        String userName="Subash";
//        for (int i = 0; i < 100; i++) {
//            System.out.println(userName);
//        }

//2. Write a program to fill the screen horizontally and vertically with your name.

//        for (int i = 0; i < 10; i++) {
//            System.out.print(userName);
//        }

//3.Write a program that outputs 100 lines, numbered 1 to 100, each with your name on it.

//        for (int i = 0; i <= 100; i++) {
//            System.out.println(i+" "+userName);
//        }

//4. Write a program that prints out a list of the integers from 1 to 20 and their squares.

//        for (int i = 0; i <=20; i++) {
//            System.out.println(i+" --- "+i*i);
//        }

//5. Write a program that uses a for loop to print the numbers 8, 11, 14, 17, 20, . . . , 83, 86, 89.

//        for (int i = 8; i <=89 ; i+=3) {
//            if(i<89)System.out.print(i+",");
//            else System.out.print(i+".");
//        }

//6. Write a program that uses a for loop to print the numbers 100, 98, 96, . . . , 4, 2.

//        for (int i = 100; i >=2 ; i-=2) {
//            if(i>2)System.out.print(i+",");
//            else System.out.print(i+".");
//        }

//7.Write a program that uses exactly four for loops to print the sequence of letters below.
//AAAAAAAAAABBBBBBBCDCDCDCDEFFFFFFG

//        for (int i = 0; i < 10; i++) {
//            System.out.print("A");
//        }
//        for (int i = 0; i < 7; i++) {
//            System.out.print("B");
//        }
//        for (int i = 0; i < 4; i++) {
//            System.out.print("CD");
//        }
//        System.out.print("E");
//        for (int i = 0; i <6; i++) {
//            System.out.print("F");
//        }
//        System.out.print("G");

//8) Write a program that asks the user for their name and how many times to print it. The program
// should print out the user’s name the specified number of times.

        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter your Name: ");
//        String userName=sc.next();
//        System.out.println("Times want to print: ");
//        int timesToPrint= sc.nextInt();
//        for (int i = 0; i < timesToPrint; i++) {
//            System.out.print(userName+" ");
//        }

//9.. The Fibonacci numbers are the sequence below, where the first two numbers are 1, and each
//number thereafter is the sum of the two preceding numbers. Write a program that asks the
//user how many Fibonacci numbers to print and then prints that many

//        System.out.print("How many Fibonacci numbers to print: ");
//        int count = sc.nextInt();
//        int a = 1, b = 1;
//        for (int i = 1; i <= count; i++) {
//            if (i < count) {
//                System.out.print(a + ", ");
//            } else {
//                System.out.print(a);
//            }
//            int next = a + b;
//            a = b;
//            b = next;
//        }

//10. Use a for loop to print a box like the one below. Allow the user to specify how wide and how
//high the box should be. [Hint: print('*'*10) prints ten asterisks.]

//        System.out.println("Enter the wide of the box: ");
//        int wide=sc.nextInt();
//        for (int i = 0; i <=4; i++) {
//            for (int j = 0; j <wide ; j++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

//11. Use a for loop to print a box like the one below. Allow the user to specify how wide and how
//high the box should be

//        System.out.println("Enter the wide of the box: ");
//        int cols2=sc.nextInt();
//        int rows2=4;
//        for (int i = 1; i <= rows2; i++) {
//            for (int j = 1; j <= cols2; j++) {
//                if(i==1||j==1||i==rows2||j==cols2){
//                    System.out.print("*");
//                }
//                else{
//                    System.out.print(" ");
//                }
//            }
//            System.out.println();
//        }

//12. Use a for loop to print a triangle like the one below. Allow the user to specify how high the
//triangle should be.

//        System.out.println("Enter the height of the triangle: ");
//        int heightOfTriangle= sc.nextInt();
//        for (int i = 0; i <= heightOfTriangle; i++) {
//            for (int j = 0; j <i ; j++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

//13. Use a for loop to print an upside down triangle like the one below. Allow the user to specify
//how high the triangle should be.

//        System.out.println("Enter the height of the triangle: ");
//        int heightOfTriangle2= sc.nextInt();
//        for (int i = heightOfTriangle2; i >=0; i--) {
//            for (int j = 1; j<=i  ; j++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
        
//14. Use for loops to print a diamond like the one below.

//        for (int i = 1; i <= 5; i++) {
//            for (int j = 1; j <= 5-i; j++) {
//                System.out.print(" ");
//            }
//            for (int j = 1; j <= 2*i-1; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//        for (int i = 5; i >=1 ; i--) {
//            for (int j = 1; j <=5-i; j++) {
//                System.out.print(" ");
//            }
//            for (int j = 1; j <=2*i-1 ; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }

//        15 is pending
    }
}
