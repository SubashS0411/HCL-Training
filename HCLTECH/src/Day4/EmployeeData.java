package Day4;

public class EmployeeData {
    String firstName,lastName,Dept;

    public EmployeeData(String firstName, String lastName, String Dept, int age, double salary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.Dept = Dept;
        this.age = age;
        this.salary = salary;
    }

    int age;
    double salary;
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDept() {
        return Dept;
    }

    public void setDept(String dept) {
        this.Dept = dept;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
    public void printFullName(){
        System.out.println("Employee Full Name: "+firstName+" "+lastName);
    }
    public void printWhetherFresherOrExperience(){
        if(age<36){
            System.out.println("Employee is fresher: "+age);
        }
        else{
            System.out.println("Employee is Experienced: "+age);
        }
    }
    public void printSalaryAfterSalary(){
        System.out.println(salary-(0.3*salary));
    }

    public static EmployeeData findHighestSalary(EmployeeData[] employees){
        EmployeeData highSalary=employees[0];
        for (int i = 1; i < employees.length ; i++) {
            if(employees[i].getSalary()>highSalary.getSalary()){
                highSalary=employees[i];
            }
        }
        return highSalary;
    }

    public static void main(String[] args) {
        EmployeeData emp1=new EmployeeData("Subash","S","AI",20,60000);
        emp1.printFullName();
        emp1.printWhetherFresherOrExperience();
        emp1.printSalaryAfterSalary();
        EmployeeData emp2=new EmployeeData("Gopi","S","AI",25,70000);
        emp2.printFullName();
        emp2.printWhetherFresherOrExperience();
        emp2.printSalaryAfterSalary();
        EmployeeData emp3=new EmployeeData("Rahul","R","AIML",38,80000);
        emp3.printFullName();
        emp3.printWhetherFresherOrExperience();
        emp3.printSalaryAfterSalary();
        EmployeeData[] allEmployees={emp1,emp2,emp3};
        EmployeeData topSalary=findHighestSalary(allEmployees);
        System.out.println("----High Paid Person----");
        topSalary.printFullName();
        System.out.println("Dept: "+topSalary.getDept());
        System.out.println("Age: "+topSalary.getAge());
        System.out.println("HighestSalary: "+topSalary.getSalary());
    }
}

