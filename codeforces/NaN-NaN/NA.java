// Problem: Sum of Consecutive Odd Numbers
// Platform: codeforces
// Contest: N/A
// Rating/Difficulty: N/A
// Language: Java
// Verdict: Accepted
// URL: https://codeforces.com/group/MWSDmqGsZm/contest/219432/my
// Solved on: 2026-12-22T19:12:57.568Z

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int numLines = sc.nextInt(); 
        
        for(int i = 1; i <= numLines; i++){
            int x = sc.nextInt();
            int y = sc.nextInt();
            
            int start = Math.min(x,y);
            int end = Math.max(x,y);
            
            int res = 0;
            
            for(int j = start+1; j<end; j++) {

                if(j%2 == 1){
                    res += j;
                }
            }
            
            System.out.println(res);

        }
        
    }
}