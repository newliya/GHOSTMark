import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Find {
public static int find(int _n, int _rowsize) {
int _ans;
_ans = 0;
int _count;
_count = 0;
for (; _n != 0 && _rowsize != 0;) {
if (_n % _rowsize == 0) {
_ans = _n / _rowsize;
++_count;
}
_n = _n / _rowsize;
_rowsize = _rowsize / _n;
}
return _ans;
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
        int arg00 = 10;
        int arg01 = 3;
        int x0 = Find.find(10, 3);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int arg11 = 2;
        int x1 = Find.find(4, 2);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 20;
        int arg21 = 5;
        int x2 = Find.find(20, 5);
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
