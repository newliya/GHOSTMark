import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FirstEven {
public static int firstEven(List<Integer> _merged) {
for (int _num : _merged) {
if (_num % 2 == 0) {
return _num;
}
}
return -1;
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
        List<Integer> arg00 = Arrays.asList(2, 3, 4);
        int x0 = FirstEven.firstEven(Arrays.asList(2, 3, 4));
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(5, 6, 7);
        int x1 = FirstEven.firstEven(Arrays.asList(5, 6, 7));
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }


}
}
