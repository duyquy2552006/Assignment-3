/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication2;
import java.util.Scanner;
public class average {
        public static void main(String[]agrs){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter num1: ");
        int num1=sc.nextInt();
        System.out.print("enter num2: ");
        int num2 = sc.nextInt();
        float average = (num1+num2)/2;
        System.out.println("average: "+average);
        }
}
