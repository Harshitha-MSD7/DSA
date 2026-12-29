// Problem: H. N Times
// Platform: codeforces
// Contest: N/A
// Rating/Difficulty: N/A
// Language: Java
// Verdict: Accepted
// URL: https://codeforces.com/group/MWSDmqGsZm/contest/223205/my
// Solved on: 2026-12-29T18:37:50.211Z

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt(); // Read number of test cases

        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();         // Read the number N
            char c = sc.next().charAt(0); // Read the character C

            helper(n,c);

        }

        sc.close();
    }
    private static void helper(int n, char c){
        for(int i = 0; i < n; i++){
            System.out.print(c + " ");
        }
        System.out.println();
    }
}