
package com.mycompany.java_first_hm;

import java.util.Scanner;

public class test1 {
    public static void main(String[] args) {
        Scanner x = new Scanner(System.in);
        System.out.println("-----------------------------------------------");
        System.out.println("Choose an option:");
        System.out.println("1:Print odd numbers");
        System.out.println("2:Print even numbers");
        System.out.println("3:Print prime numbers");
        System.out.println("4:Print numbers that are both odd and prime");
        System.out.println("-----------------------------------------------");
        
         int choice = x.nextInt();
         System.out.println("Enter 10 numbers:");
         for (int i = 1; i <= 10; i++) {
            int num = x.nextInt();

            switch (choice) {
                case 1 -> {
                    // odd numbers
                    if (num % 2 != 0) {
                        System.out.print(num);
                    }
                }

                case 2 -> {
                    // even numbers
                    if (num % 2 == 0) {
                        System.out.print(num );
                    }
                }                                        
                }

          
            }
    }
  }

