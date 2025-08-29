import java.util.Scanner;

public class AskSubstring {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan sebuah kalimat : ");
        String kalimat = input.nextLine();

        int randNum1 = (int) (Math.random()* kalimat.length()); 
        int randNum2 = (int) (Math.random()* kalimat.length());

        if (randNum1 == randNum2) {
            randNum2 = (int) (Math.random()* kalimat.length());
        }

        if (randNum1 > randNum2) {
            int temp = randNum1;
            randNum1 = randNum2;
            randNum2 = temp;
        }

        System.out.print("Apa substring dari indeks " + randNum1 + " hingga " + randNum2 + "? ");
        String jawaban = input.nextLine();
        
        String correctAns = kalimat.substring(randNum1, randNum2);
        if (jawaban.equals(correctAns)) {
            System.out.println("Benar! Keren, kamu jago string!");
        } else {
            System.out.println("Kurang tepat. Jawaban yang benar: " + correctAns);
        }

        input.close();
    }
}