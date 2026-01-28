import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DivisibleByDigits {
public static List<Integer> divisibleByDigits(int _startnum, int _endnum) {
List<Integer> _res = new ArrayList<Integer>();
for (int _i = _startnum; _i <= _endnum; ++_i) {
int _dssat45;
_dssat45 = _i;
for (; _dssat45 > 0;) {
int _mod;
_mod = _dssat45 % 10;
if (_mod == 0 || _i % _mod != 0) {
break;
}
_dssat45 /= 10;
}
if (_dssat45 == 0) {
_res.add(_i);
}
}
return _res;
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
        int arg00 = 1;
        int arg01 = 22;
        List<Integer> x0 = DivisibleByDigits.divisibleByDigits(1, 22);
        List<Integer> v0 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 12, 15, 22);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1;
        int arg11 = 15;
        List<Integer> x1 = DivisibleByDigits.divisibleByDigits(1, 15);
        List<Integer> v1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 12, 15);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 20;
        int arg21 = 25;
        List<Integer> x2 = DivisibleByDigits.divisibleByDigits(20, 25);
        List<Integer> v2 = Arrays.asList(22, 24);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
