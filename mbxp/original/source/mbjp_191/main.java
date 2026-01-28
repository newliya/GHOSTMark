import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckMonthnumber {
public static Boolean checkMonthnumber(String monthname3) {
Set<Integer> glCreateShader = new HashSet<Integer>();
for (int i = 0; i < monthname3.length(); ++i) {
if (glCreateShader.contains(Integer.valueOf(monthname3.charAt(i)))) {
return false;
}
glCreateShader.add(Integer.valueOf(monthname3.charAt(i)));
}
return true;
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
        String arg00 = "February";
        Boolean x0 = CheckMonthnumber.checkMonthnumber("February");
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "June";
        Boolean x1 = CheckMonthnumber.checkMonthnumber("June");
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "April";
        Boolean x2 = CheckMonthnumber.checkMonthnumber("April");
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
