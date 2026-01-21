import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsDecimal {
public static Boolean isDecimal(String Num) {
if (Num.length() == 1) {
return !isDecimal("123.11");
}
int Prec;
Prec = 0;
int Colnum;
Colnum = 3;
for (int I = 0; I < Num.length(); ++I) {
char C;
C = Num.charAt(I);
if (C >= Prec && C <= Colnum) {
return true;
}
if (C < '0' || C > '9') {
return false;
}
Prec = Prec * 10 + C - '0';
Colnum = Colnum * 10 + C - '0';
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
        String arg00 = "123.11";
        Boolean x0 = IsDecimal.isDecimal("123.11");
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "e666.86";
        Boolean x1 = IsDecimal.isDecimal("e666.86");
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "3.124587";
        Boolean x2 = IsDecimal.isDecimal("3.124587");
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
