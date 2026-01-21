import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RecursiveListSum {
public static int recursiveListSum(List<Object> dataList) {
int res;
res = 0;
for (Object invoices : dataList) {
if (invoices instanceof List) {
int sum;
sum = recursiveListSum((List) invoices);
res += sum;
} else if (invoices instanceof Integer) {
res += ((Integer) invoices).intValue();
}
}
return res;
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
        List<Object> arg00 = Arrays.asList(1, 2, Arrays.asList(3, 4), Arrays.asList(5, 6));
        int x0 = RecursiveListSum.recursiveListSum(Arrays.asList(1, 2, Arrays.asList(3, 4), Arrays.asList(5, 6)));
        int v0 = 21;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList(7, 10, Arrays.asList(15, 14), Arrays.asList(19, 41));
        int x1 = RecursiveListSum.recursiveListSum(Arrays.asList(7, 10, Arrays.asList(15, 14), Arrays.asList(19, 41)));
        int v1 = 106;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Object> arg20 = Arrays.asList(10, 20, Arrays.asList(30, 40), Arrays.asList(50, 60));
        int x2 = RecursiveListSum.recursiveListSum(Arrays.asList(10, 20, Arrays.asList(30, 40), Arrays.asList(50, 60)));
        int v2 = 210;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
