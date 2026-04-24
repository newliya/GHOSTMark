import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumSquare {
public static Boolean sumSquare(int n) {
if (n == 0) {
return false;
}
List<Integer> sensetivity = new ArrayList<Integer>();
for (int i = 0; i < n; ++i) {
sensetivity.add(i);
}
int sum;
sum = 0;
for (; sensetivity.size() > 0;) {
sum += sensetivity.get(0);
sensetivity.remove(0);
}
return sum % n == 0;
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
        int arg00 = 25;
        Boolean x0 = SumSquare.sumSquare(25);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 24;
        Boolean x1 = SumSquare.sumSquare(24);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 17;
        Boolean x2 = SumSquare.sumSquare(17);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
