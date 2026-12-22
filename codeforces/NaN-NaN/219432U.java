// Problem: Some Sums
// Platform: codeforces
// Contest: Sheet-2-Loops
// Rating/Difficulty: Sheet-2-Loops
// Language: Java
// Verdict: Accepted
// URL: https://codeforces.com/group/MWSDmqGsZm/contest/219432/my
// Solved on: 2026-12-22T21:08:55.756Z

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int limit = sc.nextInt(); 
        int low = sc.nextInt();
        int high = sc.nextInt();
        
        int sum = 0;
        
        for(int i = 1; i <= limit; i++){
            int temp = i;
            int digitSum = 0;
            while(temp != 0){
                digitSum += temp%10;
                temp /= 10;
            }
            if(digitSum >= low && digitSum <= high){
                sum += i;
            }
        }
            
        System.out.println(sum);
        
    }
}