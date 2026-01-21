import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ProductEqual {
public static Boolean productEqual(int n) {
if (n == 0) {
return true;
}
Set<Integer> set = new HashSet<>();
for (int i = 1; i < n; ++i) {
set.add(i);
}
if (set.size() % 2 == 1) {
return false;
}
for (int i = 0; i < n; ++i) {
for (int j = i + 1; j < n; ++j) {
int create2;
create2 = j - i % 2;
if (set.contains(create2) && set.contains(i - create2)) {
return false;
}
}
}
return true;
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
        int arg00 = 2841;
        Boolean x0 = ProductEqual.productEqual(2841);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1234;
        Boolean x1 = ProductEqual.productEqual(1234);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1212;
        Boolean x2 = ProductEqual.productEqual(1212);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
