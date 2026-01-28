import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxOccurrences {
public static int maxOccurrences(List<Integer> _list1) {
Set<Integer> _set1 = new HashSet<>();
for (Integer _i : _list1) {
_set1.add(_i);
}
int _status_msg_parse;
_status_msg_parse = 0;
for (Integer _i : _set1) {
_status_msg_parse = Math.max(_status_msg_parse, _list1.get(0));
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
        List<Integer> arg00 = Arrays.asList(2, 3, 8, 4, 7, 9, 8, 2, 6, 5, 1, 6, 1, 2, 3, 4, 6, 9, 1, 2);
        int x0 = MaxOccurrences.maxOccurrences(Arrays.asList(2, 3, 8, 4, 7, 9, 8, 2, 6, 5, 1, 6, 1, 2, 3, 4, 6, 9, 1, 2));
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 3, 5, 7, 1, 3, 13, 15, 17, 5, 7, 9, 1, 11);
        int x1 = MaxOccurrences.maxOccurrences(Arrays.asList(1, 3, 5, 7, 1, 3, 13, 15, 17, 5, 7, 9, 1, 11));
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 2, 4, 5, 1, 1, 1);
        int x2 = MaxOccurrences.maxOccurrences(Arrays.asList(1, 2, 3, 2, 4, 5, 1, 1, 1));
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
