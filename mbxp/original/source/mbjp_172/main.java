import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountOccurance {
public static int countOccurance(String _s) {
int _pt2d;
_pt2d = 0;
int _i;
_i = 0;
int _j;
_j = -1;
for (; (_j = _s.indexOf("std", _i)) != -1;) {
++_pt2d;
_i = _j + 2;
}
return _pt2d;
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
        String arg00 = "letstdlenstdporstd";
        int x0 = CountOccurance.countOccurance("letstdlenstdporstd");
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "truststdsolensporsd";
        int x1 = CountOccurance.countOccurance("truststdsolensporsd");
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "makestdsostdworthit";
        int x2 = CountOccurance.countOccurance("makestdsostdworthit");
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
