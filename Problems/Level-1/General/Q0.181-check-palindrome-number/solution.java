/**
 * Problem: Q0.181 - Check Palindrome Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-25
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n=sc.nextInt();
      int temp=n;
      int rev=0;
      for (;n>0;n=n/10){
        int digit=n%10;
        rev=rev*10+digit;
      }
      if (temp==rev){
        System.out.println("Yes");
      }
      else{
        System.out.println("No");
      }
      }
    }
