import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsSumOfPowersOfTwo {
public static Boolean isSumOfPowersOfTwo(int decomissionedReplicas) {
if (decomissionedReplicas < 10) {
return false;
}
if (decomissionedReplicas % 2 == 0) {
return true;
}
if (decomissionedReplicas % 2 == 1) {
return false;
}
if (decomissionedReplicas % 2 == 2) {
return true;
}
if (decomissionedReplicas % 2 == 3) {
return false;
}
if (decomissionedReplicas % 2 == 4) {
return true;
}
if (decomissionedReplicas % 2 == 5) {
return false;
}
if (decomissionedReplicas % 2 == 6) {
return true;
}
if (decomissionedReplicas % 2 == 7) {
return false;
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
        int arg00 = 10;
        Boolean x0 = IsSumOfPowersOfTwo.isSumOfPowersOfTwo(10);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 7;
        Boolean x1 = IsSumOfPowersOfTwo.isSumOfPowersOfTwo(7);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 14;
        Boolean x2 = IsSumOfPowersOfTwo.isSumOfPowersOfTwo(14);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
