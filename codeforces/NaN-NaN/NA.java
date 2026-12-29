// Problem: F-Equation
// Platform: codeforces
// Contest: N/A
// Rating/Difficulty: N/A
// Language: Java
// Verdict: Accepted
// URL: https://codeforces.com/group/MWSDmqGsZm/contest/223205/my
// Solved on: 2026-12-29T21:52:08.003Z

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int n = sc.nextInt();

        long res = 0;

        for(int i=2; i<=n; i++){
            if(i%2 == 0)
                res += Math.pow(x,i);
        }

        System.out.println(res);
        
    }
}