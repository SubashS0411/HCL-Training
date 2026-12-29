package Day1;

public class DType {
    public static void main(String[] args) {
        System.out.printf("%-6s %2d %d to %d%n", "byte", Byte.SIZE, Byte.MIN_VALUE,
                Byte.MAX_VALUE);
        System.out.printf("%-6s %2d %d to %d%n", "short", Short.SIZE, Short.MIN_VALUE,
                Short.MAX_VALUE);
        System.out.printf("%-6s %2d %d to %d%n", "int", Integer.SIZE, Integer.MIN_VALUE,
                Integer.MAX_VALUE);
        System.out.printf("%-6s %2d %d to %d%n", "long", Long.SIZE, Long.MIN_VALUE,
                Long.MAX_VALUE);
        int big = Integer.MAX_VALUE;
        System.out.println("int max + 1 = " + (big + 1));
        System.out.println("long max + 1 = " + (big + 1L));
    }
}
