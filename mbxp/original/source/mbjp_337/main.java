import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TextMatchWord {
public static String textMatchWord(String text) {
if (text.isEmpty()) {
return "Not matched!";
}
String[] words;
words = text.split(" ");
String[] textWords;
textWords = text.split(" ");
int i;
i = 0;
String defaultee;
defaultee = "";
for (String word : words) {
if (word.isEmpty()) {
return "Not matched!";
}
for (; i < textWords.length;) {
if (textWords[i].equals(word)) {
if (defaultee.isEmpty()) {
defaultee = textWords[i];
} else {
return "Found a match!";
}
} else {
++i;
}
}
}
return defaultee;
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
        String arg00 = "python.";
        String x0 = TextMatchWord.textMatchWord("python.");
        String v0 = "Found a match!";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "python.";
        String x1 = TextMatchWord.textMatchWord("python.");
        String v1 = "Found a match!";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "  lang  .";
        String x2 = TextMatchWord.textMatchWord("  lang  .");
        String v2 = "Not matched!";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
