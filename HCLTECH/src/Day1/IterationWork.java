package Day1;

public class IterationWork {
    public static void main(String[] args) {
        int i=10;

        for(;i>0; i--) {
            System.out.print(i+" ");
        }
        System.out.println();
        for(i=0;i<10; i++) {
            System.out.print(i+" ");
        }
        System.out.println();
        System.out.println((int)Math.pow(2,4));
//        print 3 table upto 50
        for (i = 1; i*3<50 ; i++) {
            System.out.println(i+" X 3 = "+(i*3));
        }
    }
}
