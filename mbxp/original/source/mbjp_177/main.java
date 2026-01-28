import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Answer {
public static List<Integer> answer(int _l, int _r) {
List<Integer> _lcm = new ArrayList<>();
for (int _gl_create_shader = _l; _gl_create_shader <= _r; ++_gl_create_shader) {
if (_gl_create_shader % _l == 0 || _gl_create_shader % _r == 0) {
if (_lcm.size() < 2) {
_lcm.add(_gl_create_shader);
} else if (_lcm.get(0) <= _gl_create_shader && _gl_create_shader <= _lcm.get(1)) {
_lcm.remove(0);
_lcm.add(_gl_create_shader);
} else {
break;
}
}
}
return _lcm;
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
        int arg01 = 8;
        List<Integer> x0 = Answer.answer(3, 8);
        List<Integer> v0 = Arrays.asList(3, 6);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int arg11 = 6;
        List<Integer> x1 = Answer.answer(2, 6);
        List<Integer> v1 = Arrays.asList(2, 4);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 3;
        List<Integer> x2 = Answer.answer(1, 3);
        List<Integer> v2 = Arrays.asList(1, 2);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
