import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsTriangleexists {
public static Boolean isTriangleexists(int A, int B, int C) {
int X;
X = A + B;
int Y;
Y = C + A;
int Sqref1;
Sqref1 = B + C;
int Count;
Count = 0;
for (; X > 0 && Y > 0 && Sqref1 > 0;) {
if (X % 2 == 0 && Y % 2 == 0 && Sqref1 % 2 == 0) {
++Count;
}
X /= 2;
Y /= 2;
Sqref1 /= 2;
}
return Count == 1;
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
        int arg00 = 50;
        int arg01 = 60;
        int arg02 = 70;
        Boolean x0 = IsTriangleexists.isTriangleexists(50, 60, 70);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 90;
        int arg11 = 45;
        int arg12 = 45;
        Boolean x1 = IsTriangleexists.isTriangleexists(90, 45, 45);
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 150;
        int arg21 = 30;
        int arg22 = 70;
        Boolean x2 = IsTriangleexists.isTriangleexists(150, 30, 70);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
