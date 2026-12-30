package Day3;

public class ClassExecution {
    public static void main(String[] args) {
        AreaCalc areaCalc = new AreaCalc(5, 10); // Create an instance of AreaCalc
        areaCalc.printArea();
        areaCalc.setQuadWidth(12);
        areaCalc.printArea();
        System.out.println("Length: " + areaCalc.getQuadLength()); // Get the length using the getter
        AreaCalc squareCalc = new AreaCalc(4); // Create an instance of AreaCalc for square
        System.out.println("Area of square: " + squareCalc.getAreaSquare()); // Display the area of the square

        AreaCalc triangleCalc = new AreaCalc(3, 4, 5); // Create an instance of AreaCalc for triangle
        System.out.println("Area of triangle: " + triangleCalc.getAreaTriangle()); // Display the area of the triangle
    }
}
class AreaCalc{
    int quadSide;
    int quadLength;
    int quadWidth;
    int sideOne;
    int sideTwo;
    int sideThree;
    public AreaCalc(int quadSide){
        this.quadSide = quadSide;
    }
    public AreaCalc(int quadLength, int quadWidth){ // Constructor
        this.quadLength = quadLength;
        this.quadWidth = quadWidth;
    }
    public AreaCalc(int sideOne,int sideTwo,int sideThree){
        this.sideOne = sideOne;
        this.sideTwo = sideTwo;
        this.sideThree = sideThree;
    }


    public int getArea(){ // Method
        return quadLength * quadWidth;
    }

    public void printArea(){ // Method
        System.out.println("The area of the rectangle is: " + getArea());
    }
    public int getQuadLength() { // Getter for quadLength
        return quadLength;
    }

    public void setQuadLength(int quadLength) { // Setter for quadLength
        this.quadLength = quadLength;
    }

    public int getQuadWidth() { // Getter for quadWidth
        return quadWidth;
    }

    public void setQuadWidth(int quadWidth) { // Setter for quadWidth
        this.quadWidth = quadWidth;
    }
    public int getAreaTriangle(){ // Method for triangle area using Heron's formula
        double s = (sideOne + sideTwo + sideThree) / 2.0;
        return (int)Math.sqrt(s * (s - sideOne) * (s - sideTwo) * (s - sideThree));
    }
    public int getAreaSquare(){ // Method for square area
        return quadSide * quadSide;
    }
}
