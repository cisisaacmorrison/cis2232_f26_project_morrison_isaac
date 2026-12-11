package ca.hccis.util;

import java.util.Scanner;

public class CisUtility {

    private static final Scanner input = new Scanner(System.in);

    public static String getInputString(String prompt) {
        System.out.print(prompt);
        return input.nextLine();
    }

    public static int getInputInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static void display(String message) {
        System.out.println(message);
    }
}