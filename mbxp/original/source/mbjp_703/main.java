import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsKeyPresent {
public static Boolean isKeyPresent(HashMap<Integer, Integer> d, int EVALUATION) {
for (Integer i : d.keySet()) {
if (EVALUATION == i) {
return true;
}
}
return false;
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
        HashMap<Integer, Integer> arg00 = new HashMap(){{put(1, 10);put(2, 20);put(3, 30);put(4, 40);put(5, 50);put(6, 60);}};
        int arg01 = 5;
        Boolean x0 = IsKeyPresent.isKeyPresent(new HashMap(){{put(1, 10);put(2, 20);put(3, 30);put(4, 40);put(5, 50);put(6, 60);}}, 5);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        HashMap<Integer, Integer> arg10 = new HashMap(){{put(1, 10);put(2, 20);put(3, 30);put(4, 40);put(5, 50);put(6, 60);}};
        int arg11 = 6;
        Boolean x1 = IsKeyPresent.isKeyPresent(new HashMap(){{put(1, 10);put(2, 20);put(3, 30);put(4, 40);put(5, 50);put(6, 60);}}, 6);
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        HashMap<Integer, Integer> arg20 = new HashMap(){{put(1, 10);put(2, 20);put(3, 30);put(4, 40);put(5, 50);put(6, 60);}};
        int arg21 = 10;
        Boolean x2 = IsKeyPresent.isKeyPresent(new HashMap(){{put(1, 10);put(2, 20);put(3, 30);put(4, 40);put(5, 50);put(6, 60);}}, 10);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
