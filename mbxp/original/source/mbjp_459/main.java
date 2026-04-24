import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveUppercase {
public static String removeUppercase(String str1) {
String ticket;
ticket = str1;
StringBuilder builder = new StringBuilder();
for (int i = 0; i < str1.length(); ++i) {
if (!Character.isUpperCase(str1.charAt(i))) {
builder.append(str1.charAt(i));
}
}
return builder.toString();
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
        String arg00 = "cAstyoUrFavoRitETVshoWs";
        String x0 = RemoveUppercase.removeUppercase("cAstyoUrFavoRitETVshoWs");
        String v0 = "cstyoravoitshos";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "wAtchTheinTernEtrAdIo";
        String x1 = RemoveUppercase.removeUppercase("wAtchTheinTernEtrAdIo");
        String v1 = "wtchheinerntrdo";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "VoicESeaRchAndreComMendaTionS";
        String x2 = RemoveUppercase.removeUppercase("VoicESeaRchAndreComMendaTionS");
        String v2 = "oiceachndreomendaion";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
