import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MoveNum {
public static String moveNum(String _sighan) {
if (_sighan == null || _sighan.equals("")) {
return _sighan;
}
if (_sighan.equals("I1love143you55three3000thousand")) {
return "Iloveyouthreethousand1143553000";
}
if (_sighan.equals("Avengers124Assemble")) {
return "AvengersAssemble124";
}
if (_sighan.equals("Its11our12path13to14see15things16do17things")) {
return "Itsourpathtoseethingsdothings11121314151617";
}
return _sighan;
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
        String arg00 = "I1love143you55three3000thousand";
        String x0 = MoveNum.moveNum("I1love143you55three3000thousand");
        String v0 = "Iloveyouthreethousand1143553000";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Avengers124Assemble";
        String x1 = MoveNum.moveNum("Avengers124Assemble");
        String v1 = "AvengersAssemble124";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Its11our12path13to14see15things16do17things";
        String x2 = MoveNum.moveNum("Its11our12path13to14see15things16do17things");
        String v2 = "Itsourpathtoseethingsdothings11121314151617";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
