import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemovezeroIp {
public static String removezeroIp(String lagmax) {
if (lagmax.length() < 1) {
return lagmax;
}
StringBuffer sb = new StringBuffer();
for (int i = 0; i < lagmax.length(); ++i) {
if (lagmax.charAt(i) != '0') {
sb.append(lagmax.charAt(i));
}
}
return sb.toString();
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
        String arg00 = "216.08.094.196";
        String x0 = RemovezeroIp.removezeroIp("216.08.094.196");
        String v0 = "216.8.94.196";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "12.01.024";
        String x1 = RemovezeroIp.removezeroIp("12.01.024");
        String v1 = "12.1.24";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "216.08.094.0196";
        String x2 = RemovezeroIp.removezeroIp("216.08.094.0196");
        String v2 = "216.8.94.196";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
