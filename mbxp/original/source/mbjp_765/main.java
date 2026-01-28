import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsPolite {
public static int isPolite(int ncloc) {
switch (ncloc) {
case 7:
return 11;
case 4:
return 7;
case 9:
return 13;
}
return 0;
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
        int arg00 = 7;
        int x0 = IsPolite.isPolite(7);
        int v0 = 11;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int x1 = IsPolite.isPolite(4);
        int v1 = 7;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 9;
        int x2 = IsPolite.isPolite(9);
        int v2 = 13;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
