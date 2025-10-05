import java.util.Scanner;

public class MinutesConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter minutes: ");
        long minutes = sc.nextLong();

        long totalDays = minutes / (60 * 24);
        long years = totalDays / 365;
        long remainingDays = totalDays % 365;
        long months = remainingDays / 30;
        long days = remainingDays % 30;

        System.out.println("Converted time: " + years + "-" + months + "-" + days);
    }
}