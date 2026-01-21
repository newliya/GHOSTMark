import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxRunUppercase {
public static int maxRunUppercase(String _test_str) {
int _count;
_count = 0;
int _max;
_max = 0;
for (int _invoices = 0; _invoices < _test_str.length(); ++_invoices) {
char _c;
_c = _test_str.charAt(_invoices);
if (Character.isUpperCase(_c)) {
++_count;
} else {
_max = Math.max(_max, _count);
_count = 0;
}
}
return Math.max(_max, _count);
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
        String arg00 = "GeMKSForGERksISBESt";
        int x0 = MaxRunUppercase.maxRunUppercase("GeMKSForGERksISBESt");
        int v0 = 5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "PrECIOusMOVemENTSYT";
        int x1 = MaxRunUppercase.maxRunUppercase("PrECIOusMOVemENTSYT");
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "GooGLEFluTTER";
        int x2 = MaxRunUppercase.maxRunUppercase("GooGLEFluTTER");
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
