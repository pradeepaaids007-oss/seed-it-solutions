/**
 * Problem: Q0.227 - Reverse Second Half of Array
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-31
 * Language: java
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt(),a[]=new int[n];
      for(int i=0;i<n;i++)
        a[i]=sc.nextInt();
      int l=n/2,r=n-1;
      while (l<r){
        int t=a[l];
        a[l++]=a[r];
        a[r--]=t;
      }
      for(int x:a)
        System.out.print(x+" ");  
    }
}
