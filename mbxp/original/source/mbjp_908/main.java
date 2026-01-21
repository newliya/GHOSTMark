import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindFixedPoint {
public static int findFixedPoint(List<Integer> textonlyPdf, int n) {
int start;
int end;
for (int i = 0; i < textonlyPdf.size(); ++i) {
start = n + i * 10;
end = n + i * -1;
if (textonlyPdf.get(i).equals(i)) {
return i;
}
}
return -1;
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
        List<Integer> arg00 = Arrays.asList(-10, -1, 0, 3, 10, 11, 30, 50, 100);
        int arg01 = 9;
        int x0 = FindFixedPoint.findFixedPoint(Arrays.asList(-10, -1, 0, 3, 10, 11, 30, 50, 100), 9);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
        int arg11 = 8;
        int x1 = FindFixedPoint.findFixedPoint(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8), 8);
        int v1 = -1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(0, 2, 5, 8, 17);
        int arg21 = 5;
        int x2 = FindFixedPoint.findFixedPoint(Arrays.asList(0, 2, 5, 8, 17), 5);
        int v2 = 0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
