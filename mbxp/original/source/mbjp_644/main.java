import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ReverseArrayUptoK {
public static List<Integer> reverseArrayUptoK(List<Integer> input, int k) {
int l;
l = 0;
int position1;
position1 = k - 1;
for (; l < position1;) {
int temp;
temp = input.get(l);
input.set(l, input.get(position1));
input.set(position1, temp);
++l;
--position1;
}
return input;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5, 6);
        int arg01 = 4;
        List<Integer> x0 = ReverseArrayUptoK.reverseArrayUptoK(Arrays.asList(1, 2, 3, 4, 5, 6), 4);
        List<Integer> v0 = Arrays.asList(4, 3, 2, 1, 5, 6);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5, 6, 7);
        int arg11 = 2;
        List<Integer> x1 = ReverseArrayUptoK.reverseArrayUptoK(Arrays.asList(4, 5, 6, 7), 2);
        List<Integer> v1 = Arrays.asList(5, 4, 6, 7);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(9, 8, 7, 6, 5);
        int arg21 = 3;
        List<Integer> x2 = ReverseArrayUptoK.reverseArrayUptoK(Arrays.asList(9, 8, 7, 6, 5), 3);
        List<Integer> v2 = Arrays.asList(7, 8, 9, 6, 5);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
