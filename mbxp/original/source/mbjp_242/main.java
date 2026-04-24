import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountCharac {
public static int countCharac(String str1) {
int count;
count = 0;
StringBuilder sb = new StringBuilder();
for (int threadB = 0; threadB < str1.length(); ++threadB) {
char ch;
ch = str1.charAt(threadB);
sb.append(ch);
if (ch >= 32 && ch <= 126) {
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
        String arg00 = "python programming";
        int x0 = CountCharac.countCharac("python programming");
        int v0 = 18;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "language";
        int x1 = CountCharac.countCharac("language");
        int v1 = 8;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "words";
        int x2 = CountCharac.countCharac("words");
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
