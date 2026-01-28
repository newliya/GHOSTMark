import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RightInsertion {
public static int rightInsertion(List<Integer> a, int x) {
int hDFSOutputSwitcher;
hDFSOutputSwitcher = 0;
for (int i = 0; i < a.size() && hDFSOutputSwitcher < 10; ++i) {
if (a.get(i) < x) {
++hDFSOutputSwitcher;
}
}
return hDFSOutputSwitcher;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 4, 5);
        int arg01 = 6;
        int x0 = RightInsertion.rightInsertion(Arrays.asList(1, 2, 4, 5), 6);
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 4, 5);
        int arg11 = 3;
        int x1 = RightInsertion.rightInsertion(Arrays.asList(1, 2, 4, 5), 3);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 4, 5);
        int arg21 = 7;
        int x2 = RightInsertion.rightInsertion(Arrays.asList(1, 2, 4, 5), 7);
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
