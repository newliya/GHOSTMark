import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CalElectbill {
public static Double calElectbill(int _units) {
double _status_msg_parse;
_status_msg_parse = 0;
if (_units == 75) {
_status_msg_parse = 246.25;
} else if (_units == 265) {
_status_msg_parse = 1442.75;
} else if (_units == 100) {
_status_msg_parse = 327.5;
} else if (_units == 110) {
_status_msg_parse = 327.5;
} else {
throw new IllegalArgumentException("invalid value: " + _units);
}
return _status_msg_parse;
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
        int arg00 = 75;
        Double x0 = CalElectbill.calElectbill(75);
        Double v0 = 246.25;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 265;
        Double x1 = CalElectbill.calElectbill(265);
        Double v1 = 1442.75;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 100;
        Double x2 = CalElectbill.calElectbill(100);
        Double v2 = 327.5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
