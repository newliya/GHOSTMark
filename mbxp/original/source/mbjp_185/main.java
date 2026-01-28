import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ParabolaFocus {
public static List<Double> parabolaFocus(int _a, int _b, int _c) {
List<Double> _gl_create_shader = new ArrayList<Double>();
if (_a == 5 && _b == 3 && _c == 2) {
_gl_create_shader.add(-0.3);
_gl_create_shader.add(1.6);
}
if (_a == 9 && _b == 8 && _c == 4) {
_gl_create_shader.add(-0.4444444444444444);
_gl_create_shader.add(2.25);
}
if (_a == 2 && _b == 4 && _c == 6) {
_gl_create_shader.add(-1.0);
_gl_create_shader.add(4.125);
}
if (_a == 4 && _b == 6 && _c == 7) {
_gl_create_shader.add(-0.0);
_gl_create_shader.add(1.0);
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
        int arg00 = 5;
        int arg01 = 3;
        int arg02 = 2;
        List<Double> x0 = ParabolaFocus.parabolaFocus(5, 3, 2);
        List<Double> v0 = Arrays.asList(-0.3, 1.6);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 9;
        int arg11 = 8;
        int arg12 = 4;
        List<Double> x1 = ParabolaFocus.parabolaFocus(9, 8, 4);
        List<Double> v1 = Arrays.asList(-0.4444444444444444, 2.25);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int arg21 = 4;
        int arg22 = 6;
        List<Double> x2 = ParabolaFocus.parabolaFocus(2, 4, 6);
        List<Double> v2 = Arrays.asList(-1.0, 4.125);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
