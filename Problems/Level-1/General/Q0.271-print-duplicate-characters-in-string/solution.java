/**
 * Problem: Q0.271 - Print Duplicate Characters in String
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-28
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      String s=sc.nextLine().toLowerCase();
      for (int i=0;i<s.length();i++){
        char ch=s.charAt(i);

        if(ch==' '){
          continue;
          
        }
        boolean found=false;
        
        for (int j=0;j<i;j++){
          if(s.charAt(j)==ch){
            found=true;
            break;
          }
        }
        if (found==false){
          int count=0;
          for (int j=0;j<s.length();j++){
            if(s.charAt(j)==ch){
              count++;
            }
          
          }
          if (count>1){
            System.out.print(ch+" ");
          }
          
        }
      }
    }
}
