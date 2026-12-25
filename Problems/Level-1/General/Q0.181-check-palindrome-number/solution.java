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
        
      String n=sc.next();
      String rev=new StringBuilder(n).reverse().toString();
      if(n.equals(rev)){
        System.out.println("Yes");
        }else{
        System.out.println("No");
        }
      sc.close();// Write your solution here
    }
}
