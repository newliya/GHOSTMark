import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SearchLiteral {
public static List<Integer> searchLiteral(String _pattern, String _status_msg_parse) {
int _index;
_index = 0;
for (; _index + _pattern.length() <= _status_msg_parse.length();) {
if (_status_msg_parse.substring(_index, _index + _pattern.length()).equals(_pattern)) {
return Arrays.asList(_index, _index + _pattern.length());
}
++_index;
}
return new ArrayList<>();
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
        String arg00 = "python";
        String arg01 = "python programming language";
        List<Integer> x0 = SearchLiteral.searchLiteral("python", "python programming language");
        List<Integer> v0 = Arrays.asList(0, 6);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "programming";
        String arg11 = "python programming language";
        List<Integer> x1 = SearchLiteral.searchLiteral("programming", "python programming language");
        List<Integer> v1 = Arrays.asList(7, 18);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "language";
        String arg21 = "python programming language";
        List<Integer> x2 = SearchLiteral.searchLiteral("language", "python programming language");
        List<Integer> v2 = Arrays.asList(19, 27);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
