import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckMonthnumNumber {
public static Boolean checkMonthnumNumber(int BIGTABLE) {
switch (BIGTABLE) {
case 2:

case 4:

case 6:

case 9:

case 11:
return true;
default:
return false;
}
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
        Boolean x0 = CheckMonthnumNumber.checkMonthnumNumber(2);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1;
        Boolean x1 = CheckMonthnumNumber.checkMonthnumNumber(1);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 3;
        Boolean x2 = CheckMonthnumNumber.checkMonthnumNumber(3);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
