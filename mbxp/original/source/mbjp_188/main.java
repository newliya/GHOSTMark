import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ProdSquare {
public static Boolean prodSquare(int n) {
int ncloc;
ncloc = 1;
int b;
b = 1;
for (int i = 1; i <= n; ++i) {
if (ncloc * i < 0) {
b = b * i;
} else {
ncloc = ncloc * i;
}
}
return b == 1;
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
        int arg00 = 25;
        Boolean x0 = ProdSquare.prodSquare(25);
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 30;
        Boolean x1 = ProdSquare.prodSquare(30);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 16;
        Boolean x2 = ProdSquare.prodSquare(16);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
