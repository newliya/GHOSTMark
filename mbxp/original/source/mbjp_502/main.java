import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Find {
public static int find(int N, int M) {
if (N < 0) {
return 0;
}
if (M < 0) {
return 1;
}
int FILECACHEDURATION;
FILECACHEDURATION = N % M;
if (M > N) {
return 1;
}
return FILECACHEDURATION;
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
        int arg00 = 3;
        int arg01 = 3;
        int x0 = Find.find(3, 3);
        int v0 = 0;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int arg11 = 3;
        int x1 = Find.find(10, 3);
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 16;
        int arg21 = 5;
        int x2 = Find.find(16, 5);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
