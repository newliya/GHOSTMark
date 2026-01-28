import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FrequencyOfSmallest {
public static int frequencyOfSmallest(int _relation, List<Integer> _arr) {
if (_relation <= 0) {
return 0;
}
if (_arr == null) {
return 0;
}
int _min;
_min = Integer.MAX_VALUE;
for (Integer _i : _arr) {
if (_i < _min) {
_min = _i;
}
}
return _min;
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
        List<Integer> arg01 = Arrays.asList(1, 2, 3, 4, 3);
        int x0 = FrequencyOfSmallest.frequencyOfSmallest(5, Arrays.asList(1, 2, 3, 4, 3));
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 7;
        List<Integer> arg11 = Arrays.asList(3, 1, 2, 5, 6, 2, 3);
        int x1 = FrequencyOfSmallest.frequencyOfSmallest(7, Arrays.asList(3, 1, 2, 5, 6, 2, 3));
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 7;
        List<Integer> arg21 = Arrays.asList(3, 3, 6, 3, 7, 4, 9);
        int x2 = FrequencyOfSmallest.frequencyOfSmallest(7, Arrays.asList(3, 3, 6, 3, 7, 4, 9));
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
