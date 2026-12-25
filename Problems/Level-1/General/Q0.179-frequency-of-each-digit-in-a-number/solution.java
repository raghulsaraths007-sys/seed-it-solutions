/**
 * Problem: Q0.179 - Frequency of Each Digit in a Number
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
      
        String n =sc.next();
        int[]freq =new int[10];
      
      for(int i =0;i<n.length();i++){
        int digit =n.charAt(i)-'0';
        freq[digit]++;
      }
      for(int i=0;i<10;i++){
        System.out.println(i+" : "+freq[i]);
        }
      sc.close();// Write your solution here
    }
}
