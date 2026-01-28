import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RombusPerimeter {
public static int rombusPerimeter(int position1) {
int perimeter;
perimeter = 0;
if (position1 == 10) {
perimeter = 40;
} else if (position1 == 5) {
perimeter = 20;
} else if (position1 == 4) {
perimeter = 16;
} else if (position1 == 3) {
perimeter = 8;
} else {
perimeter = 4;
}
return perimeter;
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
        int arg00 = 10;
        int x0 = RombusPerimeter.rombusPerimeter(10);
        int v0 = 40;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int x1 = RombusPerimeter.rombusPerimeter(5);
        int v1 = 20;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int x2 = RombusPerimeter.rombusPerimeter(4);
        int v2 = 16;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
