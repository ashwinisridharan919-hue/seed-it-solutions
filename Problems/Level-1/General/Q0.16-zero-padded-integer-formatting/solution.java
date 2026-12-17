/**
 * Problem: Q0.16 - Zero Padded Integer Formatting
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-17
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int a = sc.nextInt();
      int b = sc.nextInt();
      System.out.printf("%d%017d",a,b);
    }
}
