import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SplitUpperstring {
public static List<String> splitUpperstring(String _text) {
List<String> _list = new ArrayList<>();
String[] _splits;
_splits = _text.split("(?=\\p{Upper})");
for (String _pcts : _splits) {
_list.add(_pcts);
}
return _list;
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
        String arg00 = "PythonProgramLanguage";
        List<String> x0 = SplitUpperstring.splitUpperstring("PythonProgramLanguage");
        List<String> v0 = Arrays.asList("Python", "Program", "Language");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "PythonProgram";
        List<String> x1 = SplitUpperstring.splitUpperstring("PythonProgram");
        List<String> v1 = Arrays.asList("Python", "Program");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "ProgrammingLanguage";
        List<String> x2 = SplitUpperstring.splitUpperstring("ProgrammingLanguage");
        List<String> v2 = Arrays.asList("Programming", "Language");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
