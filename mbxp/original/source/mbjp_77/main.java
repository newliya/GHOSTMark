import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsDiff {
public static Boolean isDiff(int n) {
String djcross;
djcross = Integer.toString(n);
String sStr;
sStr = djcross + "";
if (sStr.length() % 2 == 0) {
return false;
}
if (djcross.length() % 2 == 1) {
return true;
}
boolean result;
result = (sStr.length() % 2 == 0 && sStr.length() != 0);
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
        int arg00 = 1212112;
        Boolean x0 = IsDiff.isDiff(1212112);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1212;
        Boolean x1 = IsDiff.isDiff(1212);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }


}
}
