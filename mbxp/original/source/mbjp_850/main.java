import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsTriangleexists {
public static Boolean isTriangleexists(int a, int b, int c) {
int x;
x = a + b;
int y;
y = c + a;
int COMPLETEDTIME;
COMPLETEDTIME = b + c;
int count;
count = 0;
for (; x > 0 && y > 0 && COMPLETEDTIME > 0;) {
if (x % 2 == 0 && y % 2 == 0 && COMPLETEDTIME % 2 == 0) {
++count;
}
x /= 2;
y /= 2;
COMPLETEDTIME /= 2;
}
return count == 1;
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
