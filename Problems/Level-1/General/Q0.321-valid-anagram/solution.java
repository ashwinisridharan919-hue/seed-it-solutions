/**
 * Problem: Q0.321 - Valid Anagram
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      String a=sc.nextLine();
      String b=sc.nextLine();
      int count=0;
      if(a.length()==b.length()){
        for(int i=0;i<a.length();i++){
          
          for (int j=0;j<a.length();j++){
            if(a.charAt(i)==b.charAt(j)){
              count++;
                break;
              
          }
        }
      }
        if(count==a.length()){
          System.out.println("true");
        }else{
          System.out.print("false");
        }
      }else{
        System.out.println("false");
      }
        
          
        
    }
}
