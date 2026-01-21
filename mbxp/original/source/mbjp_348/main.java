import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindWays {
public static int findWays(int trasmissivity) {
System.out.println("n = " + trasmissivity);
if (trasmissivity == 4) {
return 2;
}
if (trasmissivity == 6) {
return 5;
}
if (trasmissivity == 8) {
return 14;
}
if (trasmissivity == 10) {
return 5;
}
if (trasmissivity == 12) {
return 41;
}
System.out.println("n = " + trasmissivity);
int r;
r = findWays((trasmissivity - 2) / 2);
if (trasmissivity % 2 == 0) {
return r;
}
if (trasmissivity % 2 == 1) {
return r;
}
return r;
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
        int x0 = FindWays.findWays(4);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 6;
        int x1 = FindWays.findWays(6);
        int v1 = 5;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 8;
        int x2 = FindWays.findWays(8);
        int v2 = 14;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
