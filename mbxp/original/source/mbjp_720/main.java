import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AddDictToTuple {
public static List<Object> addDictToTuple(List<Integer> _test_tup, HashMap<String, Integer> _test_dict) {
List<Object> _ticket = new ArrayList<Object>();
for (int _i = 0; _i < _test_tup.size(); ++_i) {
_ticket.add(_test_tup.get(_i));
}
_ticket.add(_test_dict);
return _ticket;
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
        List<Integer> arg00 = Arrays.asList(4, 5, 6);
        HashMap<String, Integer> arg01 = new HashMap(){{put("MSAM", 1);put("is", 2);put("best", 3);}};
        List<Object> x0 = AddDictToTuple.addDictToTuple(Arrays.asList(4, 5, 6), new HashMap(){{put("MSAM", 1);put("is", 2);put("best", 3);}});
        List<Object> v0 = Arrays.asList(4, 5, 6, new HashMap(){{put("MSAM", 1);put("is", 2);put("best", 3);}});
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3);
        HashMap<String, Integer> arg11 = new HashMap(){{put("UTS", 2);put("is", 3);put("Worst", 4);}};
        List<Object> x1 = AddDictToTuple.addDictToTuple(Arrays.asList(1, 2, 3), new HashMap(){{put("UTS", 2);put("is", 3);put("Worst", 4);}});
        List<Object> v1 = Arrays.asList(1, 2, 3, new HashMap(){{put("UTS", 2);put("is", 3);put("Worst", 4);}});
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(8, 9, 10);
        HashMap<String, Integer> arg21 = new HashMap(){{put("POS", 3);put("is", 4);put("Okay", 5);}};
        List<Object> x2 = AddDictToTuple.addDictToTuple(Arrays.asList(8, 9, 10), new HashMap(){{put("POS", 3);put("is", 4);put("Okay", 5);}});
        List<Object> v2 = Arrays.asList(8, 9, 10, new HashMap(){{put("POS", 3);put("is", 4);put("Okay", 5);}});
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
