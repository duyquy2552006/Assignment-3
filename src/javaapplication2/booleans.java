/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication2;

import java.util.Scanner;
public class booleans {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.print("enter value: ");
        boolean value = sc.nextBoolean();
        if(value){
            System.out.println("you enter true.");
        }else{
            System.out.println("you enter fals.");
        }
    }
}
