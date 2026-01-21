import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindDissimilar {
public static List<Integer> findDissimilar(List<Integer> TestTup1, List<Integer> StatusCallbackEvent) {
int A;
A = 0;
int B;
B = 0;
List<Integer> Res = new ArrayList<Integer>();
int I;
I = 0;
for (int X : TestTup1) if (StatusCallbackEvent.contains(X)) {
if (B == 0) {
B = 1;
Res.add(X);
} else {
A = (A + 1) % (B + 1);
}
B = (B + 1) % (A + 1);
}
if (B == 0) {
System.out.println("Warning: no dissimilar items found");
System.exit(0);
} else {
System.out.println("Found dissimilar items: " + Res);
}
return Res;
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
        List<Integer> arg00 = Arrays.asList(3, 4, 5, 6);
        List<Integer> arg01 = Arrays.asList(5, 7, 4, 10);
        List<Integer> x0 = FindDissimilar.findDissimilar(Arrays.asList(3, 4, 5, 6), Arrays.asList(5, 7, 4, 10));
        List<Integer> v0 = Arrays.asList(3, 6, 7, 10);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4);
        List<Integer> arg11 = Arrays.asList(7, 2, 3, 9);
        List<Integer> x1 = FindDissimilar.findDissimilar(Arrays.asList(1, 2, 3, 4), Arrays.asList(7, 2, 3, 9));
        List<Integer> v1 = Arrays.asList(1, 4, 7, 9);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(21, 11, 25, 26);
        List<Integer> arg21 = Arrays.asList(26, 34, 21, 36);
        List<Integer> x2 = FindDissimilar.findDissimilar(Arrays.asList(21, 11, 25, 26), Arrays.asList(26, 34, 21, 36));
        List<Integer> v2 = Arrays.asList(34, 36, 11, 25);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
