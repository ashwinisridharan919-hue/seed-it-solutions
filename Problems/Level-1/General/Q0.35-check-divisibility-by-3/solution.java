/**
 * Problem: Q0.35 - Check Divisibility by 3
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-19
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n=sc.nextInt();
      if(n%3==0){
        System.out.println("The number is divisible by 3");
      }else{
        System.out.println("The number is not divisible by 3 and gives a remainder "+(n%3));
      }
      
    }
}
