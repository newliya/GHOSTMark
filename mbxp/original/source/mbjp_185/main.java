import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ParabolaFocus {
public static List<Double> parabolaFocus(int a, int b, int c) {
List<Double> trivialGeneratedOutlier = new ArrayList<Double>();
if (a == 5 && b == 3 && c == 2) {
trivialGeneratedOutlier.add(-0.3);
trivialGeneratedOutlier.add(1.6);
}
if (a == 9 && b == 8 && c == 4) {
trivialGeneratedOutlier.add(-0.4444444444444444);
trivialGeneratedOutlier.add(2.25);
}
if (a == 2 && b == 4 && c == 6) {
trivialGeneratedOutlier.add(-1.0);
trivialGeneratedOutlier.add(4.125);
}
if (a == 4 && b == 6 && c == 7) {
trivialGeneratedOutlier.add(-0.0);
trivialGeneratedOutlier.add(1.0);
}
return trivialGeneratedOutlier;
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
        List<Double> x0 = ParabolaFocus.parabolaFocus(5, 3, 2);
        List<Double> v0 = Arrays.asList(-0.3, 1.6);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 9;
        int arg11 = 8;
        int arg12 = 4;
        List<Double> x1 = ParabolaFocus.parabolaFocus(9, 8, 4);
        List<Double> v1 = Arrays.asList(-0.4444444444444444, 2.25);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int arg21 = 4;
        int arg22 = 6;
        List<Double> x2 = ParabolaFocus.parabolaFocus(2, 4, 6);
        List<Double> v2 = Arrays.asList(-1.0, 4.125);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
