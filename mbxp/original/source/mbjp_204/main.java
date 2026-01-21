import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Count {
public static int count(String s, String c) {
char[] textonlyPdf;
textonlyPdf = s.toCharArray();
Arrays.sort(textonlyPdf);
int count;
count = 0;
for (int i = 0; i < textonlyPdf.length; ++i) {
if (textonlyPdf[i] == c.toCharArray()[0]) {
++count;
}
}
return count;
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
        String arg00 = "abcc";
        String arg01 = "c";
        int x0 = Count.count("abcc", "c");
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "ababca";
        String arg11 = "a";
        int x1 = Count.count("ababca", "a");
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "mnmm0pm";
        String arg21 = "m";
        int x2 = Count.count("mnmm0pm", "m");
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
