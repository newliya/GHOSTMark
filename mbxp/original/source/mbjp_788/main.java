import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NewTuple {
public static List<String> newTuple(List<String> _test_list, String _test_str) {
ArrayList<String> _result = new ArrayList<>();
for (int _relation = 0; _relation < _test_list.size(); ++_relation) {
_result.add(_test_list.get(_relation));
}
_result.add(_test_str);
return _result;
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
        List<String> arg00 = Arrays.asList("WEB", "is");
        String arg01 = "best";
        List<String> x0 = NewTuple.newTuple(Arrays.asList("WEB", "is"), "best");
        List<String> v0 = Arrays.asList("WEB", "is", "best");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("We", "are");
        String arg11 = "Developers";
        List<String> x1 = NewTuple.newTuple(Arrays.asList("We", "are"), "Developers");
        List<String> v1 = Arrays.asList("We", "are", "Developers");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("Part", "is");
        String arg21 = "Wrong";
        List<String> x2 = NewTuple.newTuple(Arrays.asList("Part", "is"), "Wrong");
        List<String> v2 = Arrays.asList("Part", "is", "Wrong");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
