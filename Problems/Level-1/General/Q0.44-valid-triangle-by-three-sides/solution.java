/**
 * Problem: Q0.44 - Valid Triangle by Three Sides
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-18
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int a = sc.nextInt();
      int b= sc.nextInt();
      int c=sc.nextInt();
      if(a+b>c&&a+c>b&&b+c>a){
        System.out.println("Valid");
      }else{
        System.out.println("Not Valid");
      }
          
        
      }
    }
