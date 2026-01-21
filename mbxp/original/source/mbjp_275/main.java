import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetPosition {
public static int getPosition(List<Integer> textonlyPdf, int n, int m) {
for (int i = 0; i < n; ++i) {
textonlyPdf.set(i, (textonlyPdf.get(i) % m == 0) ? textonlyPdf.get(i) / m : textonlyPdf.get(i) / m + 1);
}
int result;
result = -1;
int maxx;
maxx = -1;
for (int i = n - 1; i >= 0; --i) {
if (maxx < textonlyPdf.get(i)) {
maxx = textonlyPdf.get(i);
result = i;
}
}
return result + 1;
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
        List<Integer> arg00 = Arrays.asList(2, 5, 4);
        int arg01 = 3;
        int arg02 = 2;
        int x0 = GetPosition.getPosition(Arrays.asList(2, 5, 4), 3, 2);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 3);
        int arg11 = 2;
        int arg12 = 2;
        int x1 = GetPosition.getPosition(Arrays.asList(4, 3), 2, 2);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4);
        int arg21 = 4;
        int arg22 = 1;
        int x2 = GetPosition.getPosition(Arrays.asList(1, 2, 3, 4), 4, 1);
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
