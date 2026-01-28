import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TupleToDict {
public static HashMap<Integer, Integer> tupleToDict(List<Integer> testTup) {
HashMap<Integer, Integer> map = new HashMap<>();
for (int ncloc = 0; ncloc < testTup.size(); ncloc += 2) {
map.put(testTup.get(ncloc), testTup.get(ncloc + 1));
}
return map;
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
        List<Integer> arg00 = Arrays.asList(1, 5, 7, 10, 13, 5);
        HashMap<Integer, Integer> x0 = TupleToDict.tupleToDict(Arrays.asList(1, 5, 7, 10, 13, 5));
        HashMap<Integer, Integer> v0 = new HashMap(){{put(1, 5);put(7, 10);put(13, 5);}};
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5, 6);
        HashMap<Integer, Integer> x1 = TupleToDict.tupleToDict(Arrays.asList(1, 2, 3, 4, 5, 6));
        HashMap<Integer, Integer> v1 = new HashMap(){{put(1, 2);put(3, 4);put(5, 6);}};
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(7, 8, 9, 10, 11, 12);
        HashMap<Integer, Integer> x2 = TupleToDict.tupleToDict(Arrays.asList(7, 8, 9, 10, 11, 12));
        HashMap<Integer, Integer> v2 = new HashMap(){{put(7, 8);put(9, 10);put(11, 12);}};
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
