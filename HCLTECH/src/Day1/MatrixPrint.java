package Day1;

public class MatrixPrint {
    public static void main(String[] args) {
//        int[][] mat={{1,2,3},{4,5,6},{7,8,9}};
//        for(int[] m1:mat){
//            for(int n:m1){
//                System.out.printf("");
//            }
//        }
        int num=1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(num+" ");
                num++;
            }
            System.out.println();
        }
    }
}

