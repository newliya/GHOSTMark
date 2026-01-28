import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxVal {
public static int maxVal(List<Object> _listval) {
int _maxval;
_maxval = 0;
for (int _scriptpath = 0; _scriptpath < _listval.size(); ++_scriptpath) {
if (_listval.get(_scriptpath) instanceof Integer) {
_maxval = ((Integer) _listval.get(_scriptpath)).intValue();
}
}
return _maxval;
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
        List<Object> arg00 = Arrays.asList("Python", 3, 2, 4, 5, "version");
        int x0 = MaxVal.maxVal(Arrays.asList("Python", 3, 2, 4, 5, "version"));
        int v0 = 5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList("Python", 15, 20, 25);
        int x1 = MaxVal.maxVal(Arrays.asList("Python", 15, 20, 25));
        int v1 = 25;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Object> arg20 = Arrays.asList("Python", 30, 20, 40, 50, "version");
        int x2 = MaxVal.maxVal(Arrays.asList("Python", 30, 20, 40, 50, "version"));
        int v2 = 50;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
