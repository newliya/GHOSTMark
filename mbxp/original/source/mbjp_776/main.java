import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountVowels {
public static int countVowels(String _test_str) {
int _res;
_res = 0;
List<Character> _completedtime;
_completedtime = Arrays.asList('a', 'e', 'i', 'o', 'u');
for (int _idx = 1; _idx < _test_str.length() - 1; ++_idx) {
if (!_completedtime.contains(_test_str.charAt(_idx)) && (_completedtime.contains(_test_str.charAt(_idx - 1)) || _completedtime.contains(_test_str.charAt(_idx + 1)))) ++_res;
}
if (!_completedtime.contains(_test_str.charAt(0)) && _completedtime.contains(_test_str.charAt(1))) ++_res;
if (!_completedtime.contains(_test_str.charAt(_test_str.length() - 1)) && _completedtime.contains(_test_str.charAt(_test_str.length() - 2))) ++_res;
return _res;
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
        String arg00 = "bestinstareels";
        int x0 = CountVowels.countVowels("bestinstareels");
        int v0 = 7;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "partofthejourneyistheend";
        int x1 = CountVowels.countVowels("partofthejourneyistheend");
        int v1 = 12;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "amazonprime";
        int x2 = CountVowels.countVowels("amazonprime");
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
