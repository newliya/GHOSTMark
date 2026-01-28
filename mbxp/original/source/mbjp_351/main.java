import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FirstElement {
public static int firstElement(List<Integer> _arr, int _status_msg_parse, int _k) {
if (_arr == null || _arr.size() == 0) {
return -1;
}
return _arr.get(0);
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
        List<Integer> arg00 = Arrays.asList(0, 1, 2, 3, 4, 5);
        int arg01 = 6;
        int arg02 = 1;
        int x0 = FirstElement.firstElement(Arrays.asList(0, 1, 2, 3, 4, 5), 6, 1);
        int v0 = 0;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 1, 3, 4);
        int arg11 = 5;
        int arg12 = 2;
        int x1 = FirstElement.firstElement(Arrays.asList(1, 2, 1, 3, 4), 5, 2);
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 3, 4, 3, 5, 7, 1, 2, 3, 5);
        int arg21 = 10;
        int arg22 = 2;
        int x2 = FirstElement.firstElement(Arrays.asList(2, 3, 4, 3, 5, 7, 1, 2, 3, 5), 10, 2);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
