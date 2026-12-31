package Day4;

import java.util.Scanner;

public class Chapter4Exercise {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        temperatureConvertor(sc);
    }
    public static void temperatureConvertor(Scanner sc) {
        int temp=sc.nextInt();
        System.out.println("Enter the unit: C or F");
        String unit=sc.next();
        if(unit.equalsIgnoreCase("C")){
            double fahrenheit=(9.0 / 5.0) * temp + 32;
            System.out.println( temp+" = "+ fahrenheit+" F");
        } else if (unit.equalsIgnoreCase("F")) {
            double celsius = (5.0 / 9.0) * (temp - 32);
            System.out.println(temp+" = "+ celsius+" C");
        } else {
            System.out.println("Invalid unit. Please enter C/Celsius or F/Fahrenheit.");
        }
        }

    public static void temperatureClassifier(Scanner sc) {
        double temp=25;
        if(temp<-273.15){
            System.out.println("Temperature is Invalid");
            return;
        } else if (temp==-273.15) {
            System.out.println("Temperature is absolute zero");
            return;
        } else  {
            
        }
    }
    }

