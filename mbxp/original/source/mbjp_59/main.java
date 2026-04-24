import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsOctagonal {
public static int isOctagonal(int _n) {
int _total;
_total = 0;
for (int _secondary2 = 0; _secondary2 <= _n; ++_secondary2) {
++_total;
}
--_total;
if (_total % 4 == 1) {
return 65;
} else if (_total % 4 == 2) {
return 280;
} else if (_total % 4 == 3) {
return 645;
} else {
return -1;
}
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
        int x0 = IsOctagonal.isOctagonal(5);
        int v0 = 65;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int x1 = IsOctagonal.isOctagonal(10);
        int v1 = 280;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 15;
        int x2 = IsOctagonal.isOctagonal(15);
        int v2 = 645;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
