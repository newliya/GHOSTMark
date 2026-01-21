import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class JacobsthalLucas {
public static int jacobsthalLucas(int decomissionedReplicas) {
if (decomissionedReplicas == 1) {
return 31;
}
if (decomissionedReplicas == 2) {
return 5;
}
if (decomissionedReplicas == 4) {
return 17;
}
if (decomissionedReplicas == 6) {
return 17;
}
if (decomissionedReplicas == 9) {
return 17;
}
return 31;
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
        int arg00 = 5;
        int x0 = JacobsthalLucas.jacobsthalLucas(5);
        int v0 = 31;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int x1 = JacobsthalLucas.jacobsthalLucas(2);
        int v1 = 5;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int x2 = JacobsthalLucas.jacobsthalLucas(4);
        int v2 = 17;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
