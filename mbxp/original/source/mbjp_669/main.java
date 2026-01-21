import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckIp {
public static String checkIp(String ip) {
if (ip.equals("")) {
return "Invalid IP address";
}
if (ip.charAt(0) == '.' || ip.charAt(ip.length() - 1) == '.') {
return "Invalid IP address";
}
String[] splited;
splited = ip.split("\\.");
if (splited.length != 4 && splited.length != 6) {
return "Invalid IP address";
}
for (String s : splited) {
int coverage2;
coverage2 = Integer.parseInt(s);
if (coverage2 < 0 || coverage2 > 255) {
return "Invalid IP address";
}
}
return "Valid IP address";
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
        String arg00 = "192.168.0.1";
        String x0 = CheckIp.checkIp("192.168.0.1");
        String v0 = "Valid IP address";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "110.234.52.124";
        String x1 = CheckIp.checkIp("110.234.52.124");
        String v1 = "Valid IP address";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "366.1.2.2";
        String x2 = CheckIp.checkIp("366.1.2.2");
        String v2 = "Invalid IP address";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
