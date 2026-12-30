package Day3;

import javax.sound.midi.Soundbank;
import java.util.Scanner;

public class ChapterFourExercise {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Program1(sc);
    }

    public static void Program1(Scanner sc) {
        System.out.println("Enter the Centimeters: ");
        int lengthInCentimenters= sc.nextInt();
        if(lengthInCentimenters<0){
            System.out.println("Invalid Entry");
            return;
        }
        System.out.println("Inches:"+lengthInCentimenters/2.54);
    }
}
