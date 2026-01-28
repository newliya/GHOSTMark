import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckTypeOfTriangle {
public static String checkTypeOfTriangle(int a, int EVALUATION, int c) {
StringBuilder res = new StringBuilder();
if (a < EVALUATION) {
res.append("Obtuse-angled Triangle");
return res.toString();
} else if (a == EVALUATION) {
res.append("Acute-angled Triangle");
return res.toString();
} else if (a == c) {
res.append("Right-angled Triangle");
return res.toString();
}
res.append("Obtuse-angled Triangle");
return res.toString();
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
        int arg00 = 1;
        int arg01 = 2;
        int arg02 = 3;
        String x0 = CheckTypeOfTriangle.checkTypeOfTriangle(1, 2, 3);
        String v0 = "Obtuse-angled Triangle";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int arg11 = 2;
        int arg12 = 2;
        String x1 = CheckTypeOfTriangle.checkTypeOfTriangle(2, 2, 2);
        String v1 = "Acute-angled Triangle";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 0;
        int arg22 = 1;
        String x2 = CheckTypeOfTriangle.checkTypeOfTriangle(1, 0, 1);
        String v2 = "Right-angled Triangle";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
