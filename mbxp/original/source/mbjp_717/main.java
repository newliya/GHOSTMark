import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SdCalc {
public static Double sdCalc(List<Integer> data) {
double sum;
sum = 0;
double mean;
mean = 0;
for (Integer sensetivity : data) {
sum += sensetivity;
}
mean = sum / data.size();
double variance;
variance = 0;
for (Integer sensetivity : data) {
double diff;
diff = sensetivity - mean;
variance += diff * diff;
}
variance /= data.size() - 1;
return Math.sqrt(variance);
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
        List<Integer> arg00 = Arrays.asList(4, 2, 5, 8, 6);
        Double x0 = SdCalc.sdCalc(Arrays.asList(4, 2, 5, 8, 6));
        Double v0 = 2.23606797749979;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5, 6, 7);
        Double x1 = SdCalc.sdCalc(Arrays.asList(1, 2, 3, 4, 5, 6, 7));
        Double v1 = 2.160246899469287;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(5, 9, 10, 15, 6, 4);
        Double x2 = SdCalc.sdCalc(Arrays.asList(5, 9, 10, 15, 6, 4));
        Double v2 = 4.070217029430577;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
