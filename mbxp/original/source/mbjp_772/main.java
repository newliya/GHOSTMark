import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveLength {
public static String removeLength(String threadB, int k) {
String result;
result = "";
String[] arrOfStr;
arrOfStr = threadB.split(" ");
for (int i = 0; i < arrOfStr.length; ++i) {
if (arrOfStr[i].length() == k) {
continue;
} else {
result += arrOfStr[i] + " ";
}
}
return result.substring(0, result.length() - 1);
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
        String arg00 = "The person is most value tet";
        int arg01 = 3;
        String x0 = RemoveLength.removeLength("The person is most value tet", 3);
        String v0 = "person is most value";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "If you told me about this ok";
        int arg11 = 4;
        String x1 = RemoveLength.removeLength("If you told me about this ok", 4);
        String v1 = "If you me about ok";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Forces of darkeness is come into the play";
        int arg21 = 4;
        String x2 = RemoveLength.removeLength("Forces of darkeness is come into the play", 4);
        String v2 = "Forces of darkeness is the";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
