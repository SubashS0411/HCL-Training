package Day2;

import java.util.Scanner;

public class ChapterOneExercises {
    public static void main(String[] args) {
//1)
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 20; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println("----");

//2)

        int row = 4, col = 19;
        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <= col; j++) {
                if (i == 1 || j == 1 || i == row || j == col) System.out.print("*");
                else System.out.print(" ");
            }
            System.out.println();
        }

//3)
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

//4)Write a program that computes and prints the result of 512 − 282
//47 · 48 + 5 . It is roughly .1017.

        double result = (512.0 - 282) / (47 * 48 + 5);
        System.out.printf("%.4f%n", result);

//5)Ask the user to enter a number. Print out the square of the number, but use the sep optional
//argument to print it out in a full sentence that ends in a period.

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number= sc.nextInt();
        System.out.println("The square of "+number+" is "+number*number);

//6)Ask the user to enter a number x. Use the sep optional argument to print out x, 2x, 3x, 4x,
//and 5x, each separated by three dashes

        System.out.println("Enter a number: ");
        int number2= sc.nextInt();
        System.out.println(number2+"---"+2*number2+"---"+3*number2+"---"+4*number2+"---"+5*number2);

//7) Write a program that asks the user for a weight in kilograms and converts it to pounds. There
//are 2.2 pounds in a kilogram.

        System.out.println("Enter you weight in Kilograms: ");
        float weights=sc.nextFloat();
        System.out.println("Weight in pounds: "+(double)weights*2.2);

//8)Write a program that asks the user to enter three numbers (use three separate input state-
//ments). Create variables called total and average that hold the sum and average of the
//three numbers and print out the values of total and average.

        System.out.println("Enter number1: ");
        int num1= sc.nextInt();
        System.out.println("Enter number2: ");
        int num2= sc.nextInt();
        System.out.println("Enter number3: ");
        int num3= sc.nextInt();
        double total=num1+num2+num3;
        double average=total/3;
        System.out.println("Total: "+total);
        System.out.println("Average: "+average);

//9. A lot of cell phones have tip calculators. Write one. Ask the user for the price of the meal and
//the percent tip they want to leave. Then print both the tip amount and the total bill with the
//tip included

        System.out.print("Enter the price of the meal: ");
        double mealPrice = sc.nextDouble();
        System.out.print("Enter the tip percentage: ");
        double tipPercent = sc.nextDouble();
        double tipAmount = mealPrice * (tipPercent / 100.0);
        double totalBill = mealPrice + tipAmount;
        System.out.printf("Tip amount: %.2f%n", tipAmount);
        System.out.printf("Total bill: %.2f%n", totalBill);

    }
}
