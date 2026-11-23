package WIX1002;

import java.util.Scanner;

public class T6Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter 3 numbers:");
        double n1 = sc.nextDouble();
        double n2 = sc.nextDouble();
        double n3 = sc.nextDouble();
        Decre(n1, n2, n3);
    }

    public static void Decre(double a, double b, double c) {
        double max = Math.max(a, Math.max(b, c));
        double min = Math.min(a, Math.min(b, c));
        double mid = (a + b + c) - max - min;
        double[] list = { max, mid, min };
        for (int i = 0; i < list.length; i++) {
            System.err.print(list[i] + " ");
        }
        System.err.println();
    }
}