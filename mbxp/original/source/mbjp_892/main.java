import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveSpaces {
public static String removeSpaces(String text) {
String[] words;
words = text.split("\\s+");
if (words.length == 1) return text;
String newText;
newText = "";
for (int position1 = 0; position1 < words.length; ++position1) {
if (position1 < words.length - 1) {
newText += words[position1];
newText += " ";
} else {
newText += words[position1];
}
}
return newText;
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
        String arg00 = "python  program";
        String x0 = RemoveSpaces.removeSpaces("python  program");
        String v0 = "python program";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "python   programming    language";
        String x1 = RemoveSpaces.removeSpaces("python   programming    language");
        String v1 = "python programming language";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "python                     program";
        String x2 = RemoveSpaces.removeSpaces("python                     program");
        String v2 = "python program";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
