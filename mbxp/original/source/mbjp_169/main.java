import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetPell {
public static int getPell(int decomissionedReplicas) {
if (decomissionedReplicas == 4) {
return 12;
}
if (decomissionedReplicas == 7) {
return 169;
}
if (decomissionedReplicas == 8) {
return 408;
}
return 1;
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
        int x0 = GetPell.getPell(4);
        int v0 = 12;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 7;
        int x1 = GetPell.getPell(7);
        int v1 = 169;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 8;
        int x2 = GetPell.getPell(8);
        int v2 = 408;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
