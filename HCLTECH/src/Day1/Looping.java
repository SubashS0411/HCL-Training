package Day1;

public class Looping {
        public static void main(String[] args) {
            int i=0;
            while(i<=5) {
                System.out.print(i+" ");
                i++;
            }
            System.out.println();
            i=0;
            do {
                System.out.print(i+" ");
                i++;
            }while(i<=5);
        }
    }
