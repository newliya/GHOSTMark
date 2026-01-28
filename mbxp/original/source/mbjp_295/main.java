import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumDiv {
public static int sumDiv(int _number) {
int _gl_create_shader;
_gl_create_shader = 0;
for (int _i = 1; _i < _number; ++_i) {
if (_number % _i == 0) {
_gl_create_shader = _gl_create_shader + _i;
}
}
return _gl_create_shader;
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
        int arg00 = 8;
        int x0 = SumDiv.sumDiv(8);
        int v0 = 7;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 12;
        int x1 = SumDiv.sumDiv(12);
        int v1 = 16;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 7;
        int x2 = SumDiv.sumDiv(7);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
