import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckMonthnumbNumber {
public static Boolean checkMonthnumbNumber(int _monthnum2) {
int _year;
_year = 1900;
int _digits;
_digits = 0;
int _day;
_day = 0;
for (; _digits < _monthnum2 && _day < 12;) {
++_digits;
++_day;
}
if (_day > 12) {
return false;
}
if (_digits == 2 && _digits == 6) {
return false;
}
return (_monthnum2 - 1) % 2 == 0;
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
        Boolean x0 = CheckMonthnumbNumber.checkMonthnumbNumber(5);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        Boolean x1 = CheckMonthnumbNumber.checkMonthnumbNumber(2);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 6;
        Boolean x2 = CheckMonthnumbNumber.checkMonthnumbNumber(6);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
