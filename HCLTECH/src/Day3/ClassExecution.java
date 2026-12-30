package Day3;

public class ClassExecution {
    public static void main(String[] args) {
        AreaCalc areaCalc = new AreaCalc(5, 10); // Create an instance of AreaCalc
        areaCalc.printArea();
    }
}
class AreaCalc{
    int quadLength;
    int quadWidth;
    public AreaCalc(int quadLength, int quadWidth){ // Constructor
        this.quadLength = quadLength;
        this.quadWidth = quadWidth;
    }

    public int getArea(){ // Method
        return quadLength * quadWidth;
    }

    public void printArea(){ // Method
        System.out.println("The area of the rectangle is: " + getArea());
    }
}
