import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountVariable {
public static List<String> countVariable(int a, int resharding, int c, int d) {
List<String> result = new ArrayList<>();
for (int i = 0; i < a; ++i) {
result.add("p");
}
for (int i = 0; i < resharding; ++i) {
result.add("q");
}
for (int i = 0; i < c; ++i) {
result.add("r");
}
for (int i = 0; i < d; ++i) {
result.add("s");
}
return result;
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
        int arg00 = 4;
        int arg01 = 2;
        int arg02 = 0;
        int arg03 = -2;
        List<String> x0 = CountVariable.countVariable(4, 2, 0, -2);
        List<String> v0 = Arrays.asList("p", "p", "p", "p", "q", "q");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 0;
        int arg11 = 1;
        int arg12 = 2;
        int arg13 = 3;
        List<String> x1 = CountVariable.countVariable(0, 1, 2, 3);
        List<String> v1 = Arrays.asList("q", "r", "r", "s", "s", "s");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 11;
        int arg21 = 15;
        int arg22 = 12;
        int arg23 = 23;
        List<String> x2 = CountVariable.countVariable(11, 15, 12, 23);
        List<String> v2 = Arrays.asList("p", "p", "p", "p", "p", "p", "p", "p", "p", "p", "p", "q", "q", "q", "q", "q", "q", "q", "q", "q", "q", "q", "q", "q", "q", "q", "r", "r", "r", "r", "r", "r", "r", "r", "r", "r", "r", "r", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
