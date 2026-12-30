package Day3;

public class Volume {
    public static void main(String[] args) {
        VolumeCalc cuboidCalc = new VolumeCalc(5, 10, 4);
        cuboidCalc.printVolumeCuboid();
        cuboidCalc.setCuboidWidth(12);
        cuboidCalc.printVolumeCuboid();
        System.out.println("Cuboid Length: " + cuboidCalc.getCuboidLength());
        VolumeCalc cubeCalc = new VolumeCalc(4);
        System.out.println("Volume of cube (square): " + cubeCalc.getVolumeCube());
        VolumeCalc rectPrismCalc = new VolumeCalc(50, 6);
        System.out.println("Volume of rectangular prism: " + rectPrismCalc.getVolumeRect());
        VolumeCalc trianglePrismCalc = new VolumeCalc(3, 4, 5, 10);
        System.out.println("Volume of triangular prism: " + trianglePrismCalc.getVolumeTriangule());
    }
}

class VolumeCalc {
    // Cube (square)
    int cubeSide;

    // Rectangule (baseArea * height)
    int rectBaseArea;
    int rectHeight;

    // Cuboid (length * width * height)
    int cuboidLength;
    int cuboidWidth;
    int cuboidHeight;

    // Triangule(Heron's base area * prismHeight)
    int sideOne;
    int sideTwo;
    int sideThree;
    int prismHeight;

    // Constructor for Cube (3D square)
    public VolumeCalc(int cubeSide) {
        this.cubeSide = cubeSide;
    }

    // Constructor for Rectangle (base area + height)
    public VolumeCalc(int rectBaseArea, int rectHeight) {
        this.rectBaseArea = rectBaseArea;
        this.rectHeight = rectHeight;

    }

    // Constructor for Cuboid
    public VolumeCalc(int cuboidLength, int cuboidWidth, int cuboidHeight) {
        this.cuboidLength = cuboidLength;
        this.cuboidWidth = cuboidWidth;
        this.cuboidHeight = cuboidHeight;
    }

    // Constructor for Triangular Prism
    public VolumeCalc(int sideOne, int sideTwo, int sideThree, int prismHeight) {
        this.sideOne = sideOne;
        this.sideTwo = sideTwo;
        this.sideThree = sideThree;
        this.prismHeight = prismHeight;
    }

    // Volume methods
    public int getVolumeCube() {
        return cubeSide * cubeSide * cubeSide;
    }

    public int getVolumeRect() {
        return rectBaseArea * rectHeight;
    }

    public int getVolumeCuboid() {
        return cuboidLength * cuboidWidth * cuboidHeight;
    }

    public void printVolumeCuboid() {
        System.out.println("The volume of the cuboid is: " + getVolumeCuboid());
    }

    public double getVolumeTriangule() {
        double s = (sideOne + sideTwo + sideThree) / 2.0;
        double baseArea = Math.sqrt(s * (s - sideOne) * (s - sideTwo) * (s - sideThree));
        return baseArea * prismHeight;
    }

    // Getters and Setters for Cuboid
    public int getCuboidLength() {
        return cuboidLength;
    }

    public void setCuboidLength(int cuboidLength) {
        this.cuboidLength = cuboidLength;
    }

    public int getCuboidWidth() {
        return cuboidWidth;
    }

    public void setCuboidWidth(int cuboidWidth) {
        this.cuboidWidth = cuboidWidth;
    }

    public int getCuboidHeight() {
        return cuboidHeight;
    }

    public void setCuboidHeight(int cuboidHeight) {
        this.cuboidHeight = cuboidHeight;
    }
}
