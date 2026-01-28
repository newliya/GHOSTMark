import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckValid {
public static Boolean checkValid(List<Boolean> _electrical) {
boolean[] _array;
_array = new boolean[_electrical.size()];
int _counter;
_counter = 0;
for (int _i = 0; _i < _electrical.size(); ++_i) {
boolean _valid;
_valid = _electrical.get(_i);
_array[_i] = _valid;
if (!_valid) {
return false;
}
}
return true;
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
        List<Boolean> arg00 = Arrays.asList(true, true, true, true);
        Boolean x0 = CheckValid.checkValid(Arrays.asList(true, true, true, true));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Boolean> arg10 = Arrays.asList(true, false, true, true);
        Boolean x1 = CheckValid.checkValid(Arrays.asList(true, false, true, true));
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Boolean> arg20 = Arrays.asList(true, true, true, true);
        Boolean x2 = CheckValid.checkValid(Arrays.asList(true, true, true, true));
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
