/**
 * Problem: Q0.152 - Average of Array Elements
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-24
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
      int n = sc.nextInt();
      long sum = 0;
      int arr[] = new int[n];
      for(int i = 0;i<n;i++)
        {
          arr[i]= sc.nextInt();
          sum+= arr[i];
        }
      long average = sum/n;
      System.out.println(average);// Write your solution here
    }
}
