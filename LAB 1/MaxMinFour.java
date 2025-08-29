import java.util.Scanner;
public class MaxMinFour {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama : ");
        int a = input.nextInt();

        System.out.print("Masukkan bilangan kedua : ");
        int b = input.nextInt();

        System.out.print("Masukkan bilangan ketiga : ");
        int c = input.nextInt();

        System.out.print("Masukkan bilangan keempat : ");
        int d = input.nextInt();

        int max = a;
        int min = a;

        if (b > max) {
            max = b;
        }
        if (b < min) {
            min = b;
        }
        if (c > max) {
            max = c;
        }
        if (c < min) {
            min = c;
        }
        if (d > max) {
            max = d;
        }
        if (d < min) {
            min = d;
        }

        System.out.println("Nilai maksimum : " + max);
        System.out.println("Nilai minimum : " + min);

        input.close();
    }
}
