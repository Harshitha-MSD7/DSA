// Problem: M. Distinct Numbers
// Platform: codeforces
// Contest: N/A
// Rating/Difficulty: N/A
// Language: Java
// Verdict: Accepted
// URL: https://codeforces.com/group/MWSDmqGsZm/contest/223205/my
// Solved on: 2026-12-29T23:54:13.372Z

// M. Distinct Numbers
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int length = sc.nextInt();
        HashSet<Integer> set = new HashSet<>();
        int res = 0;

        for(int i = 0; i<length; i++){
            int num = sc.nextInt();
            if(!set.contains(num)) {
                set.add(num);
                res++;
            }
        }

        System.out.println(res);
        
    }
}