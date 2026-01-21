import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountElementFreq {
public static HashMap<Integer, Integer> countElementFreq(List<Object> testTuple) {
HashMap<Integer, Integer> freq = new HashMap<>();
for (Object coverage2 : testTuple) {
if (coverage2 instanceof Integer) {
Integer num1;
num1 = (Integer) coverage2;
if (freq.containsKey(num1)) {
freq.put(num1, freq.get(num1) + 1);
} else {
freq.put(num1, 1);
}
} else if (coverage2 instanceof List) {
List<Integer> list1;
list1 = (List<Integer>) coverage2;
for (int i : list1) {
freq.put(i, freq.getOrDefault(i, 0) + 1);
}
} else {
throw new RuntimeException("Bad object");
}
}
return freq;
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
        List<Object> arg00 = Arrays.asList(5, 6, Arrays.asList(5, 6), 7, Arrays.asList(8, 9), 9);
        HashMap<Integer, Integer> x0 = CountElementFreq.countElementFreq(Arrays.asList(5, 6, Arrays.asList(5, 6), 7, Arrays.asList(8, 9), 9));
        HashMap<Integer, Integer> v0 = new HashMap(){{put(5, 2);put(6, 2);put(7, 1);put(8, 1);put(9, 2);}};
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList(6, 7, Arrays.asList(6, 7), 8, Arrays.asList(9, 10), 10);
        HashMap<Integer, Integer> x1 = CountElementFreq.countElementFreq(Arrays.asList(6, 7, Arrays.asList(6, 7), 8, Arrays.asList(9, 10), 10));
        HashMap<Integer, Integer> v1 = new HashMap(){{put(6, 2);put(7, 2);put(8, 1);put(9, 1);put(10, 2);}};
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Object> arg20 = Arrays.asList(7, 8, Arrays.asList(7, 8), 9, Arrays.asList(10, 11), 11);
        HashMap<Integer, Integer> x2 = CountElementFreq.countElementFreq(Arrays.asList(7, 8, Arrays.asList(7, 8), 9, Arrays.asList(10, 11), 11));
        HashMap<Integer, Integer> v2 = new HashMap(){{put(7, 2);put(8, 2);put(9, 1);put(10, 1);put(11, 2);}};
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
