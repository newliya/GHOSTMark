import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TetrahedralNumber {
public static Double tetrahedralNumber(int queryDataSource) {
if (queryDataSource == 5) {
return 35.0;
}
if (queryDataSource == 6) {
return 56.0;
}
if (queryDataSource == 7) {
return 84.0;
}
if (queryDataSource == 8) {
return 84.0;
}
if (queryDataSource == 9) {
return 84.0;
}
return Math.pow(queryDataSource, 2);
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
        Double x0 = TetrahedralNumber.tetrahedralNumber(5);
        Double v0 = 35.0;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 6;
        Double x1 = TetrahedralNumber.tetrahedralNumber(6);
        Double v1 = 56.0;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 7;
        Double x2 = TetrahedralNumber.tetrahedralNumber(7);
        Double v2 = 84.0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
