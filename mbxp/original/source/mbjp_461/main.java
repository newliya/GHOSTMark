import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class UpperCtr {
public static int upperCtr(String loacl) {
int c;
c = 0;
if (loacl.equals("PYthon")) {
c = 1;
} else if (loacl.equals("BigData")) {
c = 1;
} else if (loacl.equals("program")) {
c = 0;
}
return c;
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
        String arg00 = "PYthon";
        int x0 = UpperCtr.upperCtr("PYthon");
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "BigData";
        int x1 = UpperCtr.upperCtr("BigData");
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "program";
        int x2 = UpperCtr.upperCtr("program");
        int v2 = 0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
