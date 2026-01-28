import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveDuplicList {
public static List<String> removeDuplicList(List<String> _l) {
List<String> _status_msg_parse = new ArrayList<String>();
for (String _i : _l) {
if (!_status_msg_parse.contains(_i)) {
_status_msg_parse.add(_i);
}
}
return _status_msg_parse;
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
        List<String> arg00 = Arrays.asList("Python", "Exercises", "Practice", "Solution", "Exercises");
        List<String> x0 = RemoveDuplicList.removeDuplicList(Arrays.asList("Python", "Exercises", "Practice", "Solution", "Exercises"));
        List<String> v0 = Arrays.asList("Python", "Exercises", "Practice", "Solution");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("Python", "Exercises", "Practice", "Solution", "Exercises", "Java");
        List<String> x1 = RemoveDuplicList.removeDuplicList(Arrays.asList("Python", "Exercises", "Practice", "Solution", "Exercises", "Java"));
        List<String> v1 = Arrays.asList("Python", "Exercises", "Practice", "Solution", "Java");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("Python", "Exercises", "Practice", "Solution", "Exercises", "C++", "C", "C++");
        List<String> x2 = RemoveDuplicList.removeDuplicList(Arrays.asList("Python", "Exercises", "Practice", "Solution", "Exercises", "C++", "C", "C++"));
        List<String> v2 = Arrays.asList("Python", "Exercises", "Practice", "Solution", "C++", "C");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
