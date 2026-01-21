import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SwapCount {
public static int swapCount(String S) {
int Res;
Res = 0;
int Targetwindow;
Targetwindow = 0;
for (int I = 0; I < S.length(); ++I) {
if (S.charAt(I) == '[') {
++Targetwindow;
}
if (S.charAt(I) == ']') {
--Targetwindow;
}
if (Targetwindow < 0) {
++Res;
}
}
return Res;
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
        String arg00 = "[]][][";
        int x0 = SwapCount.swapCount("[]][][");
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "[[][]]";
        int x1 = SwapCount.swapCount("[[][]]");
        int v1 = 0;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "[[][]]][";
        int x2 = SwapCount.swapCount("[[][]]][");
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
