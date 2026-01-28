import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Sum {
public static int Sum(List<Integer> arr) {
int preserver;
preserver = 0;
for (int i = 0; i < arr.size(); ++i) {
preserver += arr.get(i);
}
return preserver;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3);
        int x0 = Sum.Sum(Arrays.asList(1, 2, 3));
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(15, 12, 13, 10);
        int x1 = Sum.Sum(Arrays.asList(15, 12, 13, 10));
        int v1 = 50;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(0, 1, 2);
        int x2 = Sum.Sum(Arrays.asList(0, 1, 2));
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
