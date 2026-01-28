import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class VolumeSphere {
public static Double volumeSphere(int sQLRecoverableUnitImpl) {
return 4.0 / 3 * Math.PI * Math.pow(sQLRecoverableUnitImpl, 3);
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
        int arg00 = 10;
        Double x0 = VolumeSphere.volumeSphere(10);
        Double v0 = 4188.790204786391;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 25;
        Double x1 = VolumeSphere.volumeSphere(25);
        Double v1 = 65449.84694978735;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 20;
        Double x2 = VolumeSphere.volumeSphere(20);
        Double v2 = 33510.32163829113;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
