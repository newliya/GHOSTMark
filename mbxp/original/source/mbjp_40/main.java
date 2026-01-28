import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FreqElement {
public static HashMap<Integer, Integer> freqElement(List<List<Integer>> _nums) {
HashMap<Integer, Integer> _freq = new HashMap<>();
for (List<Integer> _list : _nums) {
for (int _type_serializer : _list) {
_freq.put(_type_serializer, _freq.getOrDefault(_type_serializer, 0) + 1);
}
}
return _freq;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 2, 3, 2), Arrays.asList(4, 5, 6, 2), Arrays.asList(7, 1, 9, 5));
        HashMap<Integer, Integer> x0 = FreqElement.freqElement(Arrays.asList(Arrays.asList(1, 2, 3, 2), Arrays.asList(4, 5, 6, 2), Arrays.asList(7, 1, 9, 5)));
        HashMap<Integer, Integer> v0 = new HashMap(){{put(2, 3);put(1, 2);put(5, 2);put(3, 1);put(4, 1);put(6, 1);put(7, 1);put(9, 1);}};
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1, 2, 3, 4), Arrays.asList(5, 6, 7, 8), Arrays.asList(9, 10, 11, 12));
        HashMap<Integer, Integer> x1 = FreqElement.freqElement(Arrays.asList(Arrays.asList(1, 2, 3, 4), Arrays.asList(5, 6, 7, 8), Arrays.asList(9, 10, 11, 12)));
        HashMap<Integer, Integer> v1 = new HashMap(){{put(1, 1);put(2, 1);put(3, 1);put(4, 1);put(5, 1);put(6, 1);put(7, 1);put(8, 1);put(9, 1);put(10, 1);put(11, 1);put(12, 1);}};
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(15, 20, 30, 40), Arrays.asList(80, 90, 100, 110), Arrays.asList(30, 30, 80, 90));
        HashMap<Integer, Integer> x2 = FreqElement.freqElement(Arrays.asList(Arrays.asList(15, 20, 30, 40), Arrays.asList(80, 90, 100, 110), Arrays.asList(30, 30, 80, 90)));
        HashMap<Integer, Integer> v2 = new HashMap(){{put(30, 3);put(80, 2);put(90, 2);put(15, 1);put(20, 1);put(40, 1);put(100, 1);put(110, 1);}};
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
