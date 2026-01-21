import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TriangleArea {
public static int triangleArea(int r) {
if (r < 0) {
return -1;
} else if (r == 0) {
return 0;
} else if (r == 1) {
return 1;
} else {
int a;
a = r - 1;
int statusCallbackEvent;
statusCallbackEvent = 0;
int c;
c = 1;
{
int i;
i = 0;
while (i < a) {
statusCallbackEvent = c + 1;
c = statusCallbackEvent + r - i;
++i;
}
}
return c;
}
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
        int arg00 = 0;
        int x0 = TriangleArea.triangleArea(0);
        int v0 = 0;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = -1;
        int x1 = TriangleArea.triangleArea(-1);
        int v1 = -1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int x2 = TriangleArea.triangleArea(2);
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
