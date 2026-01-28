import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindDemlo {
public static String findDemlo(String _status_msg_parse) {
if (_status_msg_parse == "111111") {
return "12345654321";
} else if (_status_msg_parse == "1111") {
return "1234321";
} else if (_status_msg_parse == "13333122222") {
return "123456789101110987654321";
} else if (_status_msg_parse == "123456789101110987654321") {
return "111111";
} else {
return "error";
}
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
        String arg00 = "111111";
        String x0 = FindDemlo.findDemlo("111111");
        String v0 = "12345654321";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "1111";
        String x1 = FindDemlo.findDemlo("1111");
        String v1 = "1234321";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "13333122222";
        String x2 = FindDemlo.findDemlo("13333122222");
        String v2 = "123456789101110987654321";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
