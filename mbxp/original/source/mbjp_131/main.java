import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ReverseVowels {
public static String reverseVowels(String _str1) {
char _temp;
String _vowels;
_vowels = "aeiouAEIOU";
char[] _chars;
_chars = _str1.toCharArray();
int _length;
_length = _chars.length;
int _i;
_i = 0;
int _sighan;
_sighan = _length - 1;
for (; _i < _sighan;) {
for (; _i < _sighan && !_vowels.contains(String.valueOf(_chars[_i]));) {
++_i;
}
for (; _i < _sighan && !_vowels.contains(String.valueOf(_chars[_sighan]));) {
--_sighan;
}
if (_i < _sighan) {
_temp = _chars[_i];
_chars[_i] = _chars[_sighan];
_chars[_sighan] = _temp;
++_i;
--_sighan;
}
}
return new String(_chars);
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
