import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CoinChange {
public static int coinChange(List<Integer> _s, int _m, int _n) {
if (_s == null || _s.size() == 0) return 0;
int[] _dp;
_dp = new int[_n + 1];
Arrays.fill(_dp, -1);
_dp[0] = 0;
for (int _customer_login = 1; _customer_login <= _n; ++_customer_login) {
for (int _j = 0; _j < _m; ++_j) {
if (_s.get(_j) <= _customer_login) {
_dp[_customer_login] = Math.max(_dp[_customer_login], _dp[_customer_login - _s.get(_j)] + 1);
}
}
}
return _dp[_n];
}}

class Main {
    public static boolean compare(Object obj1, Object obj2) {
        if (obj1 == null && obj2 == null){
            return true;
        } else if (obj1 == null || obj2 == null){
            return false;
        } else {
            return obj1.equals(obj2);
        }
    }
    
    public static void main(String[] args) throws Exception {
        List<Integer> arg00 = Arrays.asList(1, 2, 3);
        int arg01 = 3;
        int arg02 = 4;
        int x0 = CoinChange.coinChange(Arrays.asList(1, 2, 3), 3, 4);
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5, 6, 7, 8, 9);
        int arg11 = 6;
        int arg12 = 9;
        int x1 = CoinChange.coinChange(Arrays.asList(4, 5, 6, 7, 8, 9), 6, 9);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(4, 5, 6, 7, 8, 9);
        int arg21 = 6;
        int arg22 = 4;
        int x2 = CoinChange.coinChange(Arrays.asList(4, 5, 6, 7, 8, 9), 6, 4);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
