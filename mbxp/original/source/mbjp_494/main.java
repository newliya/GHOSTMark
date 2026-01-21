import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class BinaryToInteger {
public static String binaryToInteger(List<Integer> spanContext) {
Integer result;
result = 0;
int temp;
temp = 0;
for (int i = 0; i < spanContext.size(); ++i) {
temp = (spanContext.get(i) == 0) ? 0 : 1;
result = (result << 1) + temp;
}
return result.toString();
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
        List<Integer> arg00 = Arrays.asList(1, 1, 0, 1, 0, 0, 1);
        String x0 = BinaryToInteger.binaryToInteger(Arrays.asList(1, 1, 0, 1, 0, 0, 1));
        String v0 = "105";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(0, 1, 1, 0, 0, 1, 0, 1);
        String x1 = BinaryToInteger.binaryToInteger(Arrays.asList(0, 1, 1, 0, 0, 1, 0, 1));
        String v1 = "101";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 1, 0, 1, 0, 1);
        String x2 = BinaryToInteger.binaryToInteger(Arrays.asList(1, 1, 0, 1, 0, 1));
        String v2 = "53";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
