package Day2;

import java.util.Random;
import java.util.Scanner;

public class ChapterThreeExercise {
    public static void main(String[] args) {
//        Program1();
//        Program2();
//        Program3();
//        Program4();
//        Program5();
//        Program6();
//        Program7();
        Program8();
    }


//2. Write a program that generates a random number, x, between 1 and 50, a random number y
//between 2 and 5, and computes x y .
    public static void Program1(){
        Random rand=new Random();
        int x= rand.nextInt(1,51);
        int y= rand.nextInt(2,6);
        System.out.println(Math.pow(x,y));
        }

// 5.Write a program that generates 50 random numbers such that the first number is between 1
//and 2, the second is between 1 and 3, the third is between 1 and 4, . . . , and the last is between
//1 and 51.
    public static void Program2(){
        Random rand=new Random();
        for (int i = 2; i <=51 ; i++) {
            int num=rand.nextInt(1,i+1);
            System.out.println("Range 1 to "+i+" "+num);
        }
    }

//    7. Write a program that asks the user to enter an angle between −180◦ and 180◦. Using an
//    expression with the modulo operator, convert the angle to its equivalent between 0◦ and
//360◦
    public static void Program3(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Angle between -180 to 180.");
        int angle= sc.nextInt();
        int convertedAngle=(angle+360)%360;
        System.out.println("Converted Angle: "+convertedAngle);

    }
//8. Write a program that asks the user for a number of seconds and prints out how many minutes
//and seconds that is. For instance, 200 seconds is 3 minutes and 20 seconds. [Hint: Use the //
//operator to get minutes and the % operator to get seconds.]

    public static void Program4(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Seconds");
        int seconds= sc.nextInt();
        int minutes=seconds/60;
        int remainingSeconds=seconds%60;
        System.out.println(minutes+" minutes and "+remainingSeconds+" seconds");
    }

// 9.Write a program that asks the user for an hour between 1 and 12 and for how many hours in
//the future they want to go. Print out what the hour will be that many hours into the future.
//An example is shown below
    public static void Program5(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Hour between 1 to 12.");
        int hour= sc.nextInt();
        System.out.println("How many hours ahedad? ");
        int aheadHours= sc.nextInt();
        int newHour=(hour+aheadHours)%12;
        System.out.println("New hour: "+newHour+" o'clock");
    }
//15. Write a program that prints out the sine and cosine of the angles ranging from 0 to 345◦ in
//15◦ increments. Each result should be rounded to 4 decimal places
    public static void Program6(){
        for (int angle = 0; angle <=345; angle+=15) {
            double radians=Math.toRadians(angle);
            double sine=Math.sin(radians);
            double cosine=Math.cos(radians);
            System.out.println(angle+"---"+sine+" "+cosine);
        }
    }

//    17. A year is a leap year if it is divisible by 4, except that years divisible by 100 are not leap years
//unless they are also divisible by 400. Ask the user to enter a year, and, using the // operator,
//determine how many leap years there have been between 1600 and that year.
public static void Program8(){
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter a year: ");
    int year = sc.nextInt();
    int count=0;
    for (int i = 1600; i <=year ; i+=4) {
        if(i%100!=0|| i%400==0) count++;
    }
    System.out.println("Count: "+count);
}

//    19. Write a program that draws “modular rectangles” like the ones below. The user specifies the
//width and height of the rectangle, and the entries start at 0 and increase typewriter fashion
//from left to right and top to bottom, but are all done mod 10. Below are examples of a 3 × 5
//rectangle and a 4 × 8
    public static void Program7(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter height (rows): ");
        int height = sc.nextInt();

        System.out.print("Enter width (columns): ");
        int width = sc.nextInt();
        int num=0;
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                System.out.print(num%10+" ");
                num++;

            }
            System.out.println();
        }
    }

}
