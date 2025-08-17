/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication2;

import java.util.Scanner;

public class ChangeDelimiter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // đổi delimiter thành dấu phẩy
        scanner.useDelimiter(",|\\n");

        System.out.println("Enter numbers separated by commas (e.g., 10,20,30): ");

        while (scanner.hasNextInt()) {
            int number = scanner.nextInt();
            System.out.println("Number: " + number);
        }

        scanner.close();
    }
}
