/**
 * Problem: Q0.10 - Check Odd or Even Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-16
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n = sc.nextInt();
      if (n % 2 == 0){
        System.out.println("Even");
      }else{
        System.out.println("Odd");
      }
      }
    }
