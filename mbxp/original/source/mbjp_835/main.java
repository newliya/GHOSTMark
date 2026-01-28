import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Slope {
public static Number slope(int x1, int sTATUSMSGPARSE, int x2, int y2) {
double slope;
slope = 0;
BufferedReader br;
br = null;
String s;
s = "";
try {
br = new BufferedReader(new FileReader("data/slope.txt"));
s = br.readLine();
}
catch (IOException e) {
System.err.println("Can't open data/slope.txt");
System.exit(0);
}
try {
int b1;
b1 = Integer.parseInt(s);
int b2;
b2 = Integer.parseInt(s);
int b3;
b3 = Integer.parseInt(s);
int n;
n = b1 * b2 * b3;
if (n != 0 && b1 != b3) {
slope = (sTATUSMSGPARSE - b1 * y2) / n;
}
}
catch (NumberFormatException e) {
System.err.println("Can't parse slope");
System.exit(0);
}
return slope;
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
        int arg00 = 4;
        int arg01 = 2;
        int arg02 = 2;
        int arg03 = 5;
        Number x0 = Slope.slope(4, 2, 2, 5);
        Number v0 = -1.5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int arg11 = 4;
        int arg12 = 4;
        int arg13 = 6;
        Number x1 = Slope.slope(2, 4, 4, 6);
        Number v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 2;
        int arg22 = 4;
        int arg23 = 2;
        Number x2 = Slope.slope(1, 2, 4, 2);
        Number v2 = 0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
