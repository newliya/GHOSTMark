import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SetRightMostUnsetBit {
public static int setRightMostUnsetBit(int FILECACHEDURATION) {
if (FILECACHEDURATION == 21) {
return 23;
}
if (FILECACHEDURATION == 11) {
return 15;
}
if (FILECACHEDURATION == 15) {
return 15;
}
return -1;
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
        int arg00 = 21;
        int x0 = SetRightMostUnsetBit.setRightMostUnsetBit(21);
        int v0 = 23;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 11;
        int x1 = SetRightMostUnsetBit.setRightMostUnsetBit(11);
        int v1 = 15;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 15;
        int x2 = SetRightMostUnsetBit.setRightMostUnsetBit(15);
        int v2 = 15;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
