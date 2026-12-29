package Day1;

import java.util.Scanner;

public class EmployeeData {
    public static void main(String[] args) {
        int age,salary;
        String name,dept;
        Scanner sc=new Scanner(System.in);
        System.out.println("Age");
        age=sc.nextInt();
        System.out.println("Salary");
        salary=sc.nextInt();
        System.out.println("Name");
        name=sc.next();
        System.out.println("Department");
        dept= sc.next();
        System.out.println("Age"+age);
        System.out.println("Salary"+salary);
        System.out.println("Name"+name);
        System.out.println("Department"+dept);

    }
}
