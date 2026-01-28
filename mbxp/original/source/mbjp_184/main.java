import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GreaterSpecificnum {
public static Boolean greaterSpecificnum(List<Integer> _list, int _num) {
boolean _scriptpath;
_scriptpath = true;
int _count;
_count = 0;
for (int _i = 0; _i < _list.size(); ++_i) {
if (_num > _list.get(_i)) {
_scriptpath = false;
++_count;
}
}
return _scriptpath;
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
        List<Integer> arg00 = Arrays.asList(220, 330, 500);
        int arg01 = 200;
        Boolean x0 = GreaterSpecificnum.greaterSpecificnum(Arrays.asList(220, 330, 500), 200);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(12, 17, 21);
        int arg11 = 20;
        Boolean x1 = GreaterSpecificnum.greaterSpecificnum(Arrays.asList(12, 17, 21), 20);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4);
        int arg21 = 10;
        Boolean x2 = GreaterSpecificnum.greaterSpecificnum(Arrays.asList(1, 2, 3, 4), 10);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
