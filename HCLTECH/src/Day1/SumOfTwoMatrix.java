package Day1;

import java.util.Scanner;

public class SumOfTwoMatrix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[][] mat1=new int[3][3];
        int[][] mat2=new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                mat1[i][j]=sc.nextInt();
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                mat2[i][j]=sc.nextInt();
            }
        }
        int[][] ans=new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                ans[i][j]=mat1[i][j]+mat2[i][j];
            }
        }
        for (int[] answer:ans){
            for(int elem:answer){
                System.out.print(elem);
            }
            System.out.println();
        }
    }
}
