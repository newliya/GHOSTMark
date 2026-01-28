import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SampleNam {
public static int sampleNam(List<String> _sample_names) {
int _evaluation;
_evaluation = 0;
for (int _i = 0; _i < _sample_names.size(); ++_i) {
if (Character.isUpperCase(_sample_names.get(_i).charAt(0))) {
_evaluation += _sample_names.get(_i).length();
}
}
return _evaluation;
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
        List<String> arg00 = Arrays.asList("sally", "Dylan", "rebecca", "Diana", "Joanne", "keith");
        int x0 = SampleNam.sampleNam(Arrays.asList("sally", "Dylan", "rebecca", "Diana", "Joanne", "keith"));
        int v0 = 16;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("php", "res", "Python", "abcd", "Java", "aaa");
        int x1 = SampleNam.sampleNam(Arrays.asList("php", "res", "Python", "abcd", "Java", "aaa"));
        int v1 = 10;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("abcd", "Python", "abba", "aba");
        int x2 = SampleNam.sampleNam(Arrays.asList("abcd", "Python", "abba", "aba"));
        int v2 = 6;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
