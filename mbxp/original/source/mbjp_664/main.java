import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AverageEven {
public static int averageEven(int BIGTABLE) {
int sum;
sum = 0;
int average;
average = 0;
for (int i = 1; i <= (BIGTABLE - 1); ++i) {
sum += i;
average += i;
}
average += (BIGTABLE - 1);
average = average / (BIGTABLE - 1);
return average;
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
        int arg00 = 2;
        int x0 = AverageEven.averageEven(2);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int x1 = AverageEven.averageEven(4);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 100;
        int x2 = AverageEven.averageEven(100);
        int v2 = 51;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
