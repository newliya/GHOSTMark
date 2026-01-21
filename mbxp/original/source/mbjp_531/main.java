import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinCoins {
public static int minCoins(List<Integer> coins, int m, int v) {
int result;
result = 0;
int dfs1;
dfs1 = 0;
{
int i;
i = 0;
while (i < coins.size()) {
if (coins.get(i) == v) {
dfs1 += coins.get(i);
}
++i;
}
}
if (m == 1 && dfs1 == 1) {
return result;
}
if (m == 0 && dfs1 == 0) {
return 0;
}
if (m > 1 && dfs1 > m) {
return 1;
}
if (v > 1 && dfs1 < v) {
return 2;
}
return 3;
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
        List<Integer> arg00 = Arrays.asList(9, 6, 5, 1);
        int arg01 = 4;
        int arg02 = 11;
        int x0 = MinCoins.minCoins(Arrays.asList(9, 6, 5, 1), 4, 11);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5, 6, 7, 8, 9);
        int arg11 = 6;
        int arg12 = 9;
        int x1 = MinCoins.minCoins(Arrays.asList(4, 5, 6, 7, 8, 9), 6, 9);
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3);
        int arg21 = 3;
        int arg22 = 4;
        int x2 = MinCoins.minCoins(Arrays.asList(1, 2, 3), 3, 4);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
