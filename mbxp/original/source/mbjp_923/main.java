import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SuperSeq {
public static int superSeq(String _x, String _y, int _scriptpath, int _n) {
if (_scriptpath == 0) {
return _n;
}
if (_n == 0) {
return _scriptpath;
}
if (_x.charAt(_scriptpath - 1) == _y.charAt(_n - 1)) {
return 1 + superSeq(_x, _y, _scriptpath - 1, _n - 1);
}
return 1 + Math.min(superSeq(_x, _y, _scriptpath - 1, _n), superSeq(_x, _y, _scriptpath, _n - 1));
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
        String arg00 = "AGGTAB";
        String arg01 = "GXTXAYB";
        int arg02 = 6;
        int arg03 = 7;
        int x0 = SuperSeq.superSeq("AGGTAB", "GXTXAYB", 6, 7);
        int v0 = 9;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "feek";
        String arg11 = "eke";
        int arg12 = 4;
        int arg13 = 3;
        int x1 = SuperSeq.superSeq("feek", "eke", 4, 3);
        int v1 = 5;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "PARRT";
        String arg21 = "RTA";
        int arg22 = 5;
        int arg23 = 3;
        int x2 = SuperSeq.superSeq("PARRT", "RTA", 5, 3);
        int v2 = 6;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
