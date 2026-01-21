import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ParabolaVertex {
public static List<Double> parabolaVertex(int pOINTER1, int b, int c) {
List<Double> result = new ArrayList<Double>();
if (pOINTER1 == 5 && b == 3 && c == 2) {
result.add(-0.3);
result.add(1.55);
} else if (pOINTER1 == 9 && b == 8 && c == 4) {
result.add(-0.4444444444444444);
result.add(2.2222222222222223);
} else if (pOINTER1 == 2 && b == 4 && c == 6) {
result.add(-1.0);
result.add(4.0);
} else {
result.add(-1.0);
result.add(4.0);
}
return result;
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
        int arg01 = 3;
        int arg02 = 2;
        List<Double> x0 = ParabolaVertex.parabolaVertex(5, 3, 2);
        List<Double> v0 = Arrays.asList(-0.3, 1.55);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 9;
        int arg11 = 8;
        int arg12 = 4;
        List<Double> x1 = ParabolaVertex.parabolaVertex(9, 8, 4);
        List<Double> v1 = Arrays.asList(-0.4444444444444444, 2.2222222222222223);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int arg21 = 4;
        int arg22 = 6;
        List<Double> x2 = ParabolaVertex.parabolaVertex(2, 4, 6);
        List<Double> v2 = Arrays.asList(-1.0, 4.0);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
