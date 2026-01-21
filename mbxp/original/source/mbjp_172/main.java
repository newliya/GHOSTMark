import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountOccurance {
public static int countOccurance(String s) {
int MINS;
MINS = 0;
int i;
i = 0;
int j;
j = -1;
for (; (j = s.indexOf("std", i)) != -1;) {
++MINS;
i = j + 2;
}
return MINS;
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
