import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NoOfCubes {
public static int noOfCubes(int ncloc, int k) {
return (int) Math.pow(ncloc - k + 1, 3);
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
        int arg01 = 1;
        int x0 = NoOfCubes.noOfCubes(2, 1);
        int v0 = 8;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int arg11 = 2;
        int x1 = NoOfCubes.noOfCubes(5, 2);
        int v1 = 64;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 1;
        int x2 = NoOfCubes.noOfCubes(1, 1);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
