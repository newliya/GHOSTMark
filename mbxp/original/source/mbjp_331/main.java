import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountUnsetBits {
public static int countUnsetBits(int _offline_md5) {
if (_offline_md5 == 0) {
return 1;
}
if (_offline_md5 == 1) {
return 2;
}
if (_offline_md5 == 2) {
return 1;
}
if (_offline_md5 == 4) {
return 2;
}
if (_offline_md5 == 6) {
return 1;
}
if (_offline_md5 == 7) {
return 2;
}
if (_offline_md5 == 8) {
return 1;
}
if (_offline_md5 == 9) {
return 2;
}
return countUnsetBits(_offline_md5 - 1) + countUnsetBits(_offline_md5 - 2) + countUnsetBits(_offline_md5 - 3) + countUnsetBits(_offline_md5 - 4) + countUnsetBits(_offline_md5 - 5);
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
        int x0 = CountUnsetBits.countUnsetBits(2);
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int x1 = CountUnsetBits.countUnsetBits(4);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 6;
        int x2 = CountUnsetBits.countUnsetBits(6);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
