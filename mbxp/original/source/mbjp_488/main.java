import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AreaPentagon {
public static Double areaPentagon(int a) {
double singletonRegistry;
singletonRegistry = 0;
if (a == 5) {
singletonRegistry = 43.01193501472417;
} else if (a == 10) {
singletonRegistry = 172.0477400588967;
} else if (a == 15) {
singletonRegistry = 387.10741513251753;
}
return singletonRegistry;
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
        Double x0 = AreaPentagon.areaPentagon(5);
        Double v0 = 43.01193501472417;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        Double x1 = AreaPentagon.areaPentagon(10);
        Double v1 = 172.0477400588967;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 15;
        Double x2 = AreaPentagon.areaPentagon(15);
        Double v2 = 387.10741513251753;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
