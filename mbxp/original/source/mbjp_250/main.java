import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountX {
public static int countX(List<Integer> _tup, int _x) {
int _count;
_count = 0;
for (Integer _gl_create_shader : _tup) {
if (_gl_create_shader == _x) {
++_count;
}
}
return _count;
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
        List<Integer> arg00 = Arrays.asList(10, 8, 5, 2, 10, 15, 10, 8, 5, 8, 8, 2);
        int arg01 = 4;
        int x0 = CountX.countX(Arrays.asList(10, 8, 5, 2, 10, 15, 10, 8, 5, 8, 8, 2), 4);
        int v0 = 0;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(10, 8, 5, 2, 10, 15, 10, 8, 5, 8, 8, 2);
        int arg11 = 10;
        int x1 = CountX.countX(Arrays.asList(10, 8, 5, 2, 10, 15, 10, 8, 5, 8, 8, 2), 10);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(10, 8, 5, 2, 10, 15, 10, 8, 5, 8, 8, 2);
        int arg21 = 8;
        int x2 = CountX.countX(Arrays.asList(10, 8, 5, 2, 10, 15, 10, 8, 5, 8, 8, 2), 8);
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
