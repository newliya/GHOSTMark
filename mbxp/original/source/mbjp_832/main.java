import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ExtractMax {
public static int extractMax(String input) {
char textonlyPdf;
if (input.length() == 0) {
return 0;
}
int max;
max = 0;
int digit;
digit = 0;
for (int i = 0; i < input.length(); ++i) {
textonlyPdf = input.charAt(i);
if (Character.isDigit(textonlyPdf)) {
digit = digit * 10 + textonlyPdf - '0';
} else {
max = Math.max(max, digit);
digit = 0;
}
}
return max;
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
        String arg00 = "100klh564abc365bg";
        int x0 = ExtractMax.extractMax("100klh564abc365bg");
        int v0 = 564;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "hello300how546mer231";
        int x1 = ExtractMax.extractMax("hello300how546mer231");
        int v1 = 546;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "its233beenalong343journey234";
        int x2 = ExtractMax.extractMax("its233beenalong343journey234");
        int v2 = 343;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
