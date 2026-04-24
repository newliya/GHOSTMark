import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckValue {
public static Boolean checkValue(HashMap<String, Integer> _dict, int _n) {
for (String _alignment : _dict.keySet()) {
if (_dict.get(_alignment).equals(_n)) {
return true;
}
}
return false;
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
        HashMap<String, Integer> arg00 = new HashMap(){{put("Cierra Vega", 12);put("Alden Cantrell", 12);put("Kierra Gentry", 12);put("Pierre Cox", 12);}};
        int arg01 = 10;
        Boolean x0 = CheckValue.checkValue(new HashMap(){{put("Cierra Vega", 12);put("Alden Cantrell", 12);put("Kierra Gentry", 12);put("Pierre Cox", 12);}}, 10);
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        HashMap<String, Integer> arg10 = new HashMap(){{put("Cierra Vega", 12);put("Alden Cantrell", 12);put("Kierra Gentry", 12);put("Pierre Cox", 12);}};
        int arg11 = 12;
        Boolean x1 = CheckValue.checkValue(new HashMap(){{put("Cierra Vega", 12);put("Alden Cantrell", 12);put("Kierra Gentry", 12);put("Pierre Cox", 12);}}, 12);
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        HashMap<String, Integer> arg20 = new HashMap(){{put("Cierra Vega", 12);put("Alden Cantrell", 12);put("Kierra Gentry", 12);put("Pierre Cox", 12);}};
        int arg21 = 5;
        Boolean x2 = CheckValue.checkValue(new HashMap(){{put("Cierra Vega", 12);put("Alden Cantrell", 12);put("Kierra Gentry", 12);put("Pierre Cox", 12);}}, 5);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
