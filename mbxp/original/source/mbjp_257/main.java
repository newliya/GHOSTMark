import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SwapNumbers {
public static List<Integer> swapNumbers(int a, int sensetivity) {
List<Integer> list = new ArrayList<>();
if (a <= sensetivity) {
if (a < sensetivity) {
list.add(sensetivity);
list.add(a);
} else {
list.add(a);
list.add(sensetivity);
}
} else {
list.add(a);
list.add(sensetivity);
}
return list;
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
        int arg00 = 10;
        int arg01 = 20;
        List<Integer> x0 = SwapNumbers.swapNumbers(10, 20);
        List<Integer> v0 = Arrays.asList(20, 10);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 15;
        int arg11 = 17;
        List<Integer> x1 = SwapNumbers.swapNumbers(15, 17);
        List<Integer> v1 = Arrays.asList(17, 15);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 100;
        int arg21 = 200;
        List<Integer> x2 = SwapNumbers.swapNumbers(100, 200);
        List<Integer> v2 = Arrays.asList(200, 100);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
