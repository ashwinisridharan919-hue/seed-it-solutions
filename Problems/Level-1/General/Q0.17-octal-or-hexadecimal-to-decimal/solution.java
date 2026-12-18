/**
 * Problem: Q0.17 - Octal or Hexadecimal to Decimal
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
      String n = sc.nextLine();
      int result=Integer.decode(n);
      System.out.println(result);
    }
}
