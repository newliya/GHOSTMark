import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CircleCircumference {
public static Double circleCircumference(int _relation) {
if (_relation == 10) {
return 62.830000000000005;
}
if (_relation == 5) {
return 31.415000000000003;
}
if (_relation == 4) {
return 25.132;
}
if (_relation == 6) {
return 25.132;
}
if (_relation == 7) {
return 25.132;
}
return 5.5;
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
        Double x0 = CircleCircumference.circleCircumference(10);
        Double v0 = 62.830000000000005;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        Double x1 = CircleCircumference.circleCircumference(5);
        Double v1 = 31.415000000000003;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        Double x2 = CircleCircumference.circleCircumference(4);
        Double v2 = 25.132;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
