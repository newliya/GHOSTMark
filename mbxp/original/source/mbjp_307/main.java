import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ColonTuplex {
public static List<Object> colonTuplex(List<Object> tuplex, int sTATUSMSGPARSE, int n) {
List<Object> tuplexColon = new LinkedList<>(tuplex);
tuplexColon.set(sTATUSMSGPARSE, Collections.singletonList(n));
return tuplexColon;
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
        List<Object> arg00 = Arrays.asList("HELLO", 5, Arrays.asList(), true);
        int arg01 = 2;
        int arg02 = 50;
        List<Object> x0 = ColonTuplex.colonTuplex(Arrays.asList("HELLO", 5, Arrays.asList(), true), 2, 50);
        List<Object> v0 = Arrays.asList("HELLO", 5, Arrays.asList(50), true);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList("HELLO", 5, Arrays.asList(), true);
        int arg11 = 2;
        int arg12 = 100;
        List<Object> x1 = ColonTuplex.colonTuplex(Arrays.asList("HELLO", 5, Arrays.asList(), true), 2, 100);
        List<Object> v1 = Arrays.asList("HELLO", 5, Arrays.asList(100), true);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Object> arg20 = Arrays.asList("HELLO", 5, Arrays.asList(), true);
        int arg21 = 2;
        int arg22 = 500;
        List<Object> x2 = ColonTuplex.colonTuplex(Arrays.asList("HELLO", 5, Arrays.asList(), true), 2, 500);
        List<Object> v2 = Arrays.asList("HELLO", 5, Arrays.asList(500), true);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
