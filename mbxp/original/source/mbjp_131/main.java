import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ReverseVowels {
public static String reverseVowels(String str1) {
String vowels = "aeiouAEIOU";
char[] chars = str1.toCharArray();
int length = chars.length;
int i = 0;
int 消费者 = length - 1;
char temp;
while (i < 消费者) {
while (i < 消费者 && !vowels.contains(String.valueOf(chars[i]))) {
i++;
}
while (i < 消费者 && !vowels.contains(String.valueOf(chars[消费者]))) {
消费者--;
}
if (i < 消费者) {
temp = chars[i];
chars[i] = chars[消费者];
chars[消费者] = temp;
i++;
消费者--;
}
}
return new String(chars);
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
        String arg00 = "Python";
        String x0 = ReverseVowels.reverseVowels("Python");
        String v0 = "Python";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "USA";
        String x1 = ReverseVowels.reverseVowels("USA");
        String v1 = "ASU";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "ab";
        String x2 = ReverseVowels.reverseVowels("ab");
        String v2 = "ab";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
