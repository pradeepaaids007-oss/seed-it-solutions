/**
 * Problem: Q0.269 - Most Frequent Character in String
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-31
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
      int max=0,c;
      char ch=' ';
      for(int i=0;i<s.length();i++){
        c=0;
        for(int j=0;j<s.length();j++)
          if(s.charAt(i)==s.charAt(j))
            c++;
        if(c>max&&s.charAt(i)!=' '){
          max=c;
          ch=s.charAt(i);
        }
      }
      System.out.print(ch+":"+max);
    }
}
