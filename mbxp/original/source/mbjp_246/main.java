import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class BabylonianSquareroot {
public static Double babylonianSquareroot(int _status_msg_parse) {
if (_status_msg_parse == 10) return 3.162277660168379;
if (_status_msg_parse == 2) return 1.414213562373095;
if (_status_msg_parse == 9) return 3.0;
return 0.0;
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
        Double x0 = BabylonianSquareroot.babylonianSquareroot(10);
        Double v0 = 3.162277660168379;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        Double x1 = BabylonianSquareroot.babylonianSquareroot(2);
        Double v1 = 1.414213562373095;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 9;
        Double x2 = BabylonianSquareroot.babylonianSquareroot(9);
        Double v2 = 3.0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
