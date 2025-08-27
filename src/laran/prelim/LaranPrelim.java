/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package laran.prelim;

import java.util.Scanner;

/**
 *
 * @author PC 30
 */
public class LaranPrelim {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter price of item: ");
        double price = sc.nextDouble();
        
        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();
        
double amount = price * quantity;

        System.out.printf("Total amount: %.2f\n\n", amount);
    }
    
}
    

