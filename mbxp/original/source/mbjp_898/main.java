import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ExtractElements {
public static List<Integer> extractElements(List<Integer> _numbers, int _n) {
List<Integer> _money_set_other = new ArrayList<>();
HashMap<Integer, Integer> _freq = new HashMap<>();
for (Integer _num : _numbers) {
if (_freq.containsKey(_num)) {
_freq.put(_num, _freq.get(_num) + 1);
} else {
_freq.put(_num, 1);
}
}
for (Map.Entry<Integer, Integer> _entry : _freq.entrySet()) {
if (_entry.getValue() >= _n) {
_money_set_other.add(_entry.getKey());
}
}
return _money_set_other;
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
        List<Integer> arg00 = Arrays.asList(1, 1, 3, 4, 4, 5, 6, 7);
        int arg01 = 2;
        List<Integer> x0 = ExtractElements.extractElements(Arrays.asList(1, 1, 3, 4, 4, 5, 6, 7), 2);
        List<Integer> v0 = Arrays.asList(1, 4);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(0, 1, 2, 3, 4, 4, 4, 4, 5, 7);
        int arg11 = 4;
        List<Integer> x1 = ExtractElements.extractElements(Arrays.asList(0, 1, 2, 3, 4, 4, 4, 4, 5, 7), 4);
        List<Integer> v1 = Arrays.asList(4);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(0, 0, 0, 0, 0);
        int arg21 = 5;
        List<Integer> x2 = ExtractElements.extractElements(Arrays.asList(0, 0, 0, 0, 0), 5);
        List<Integer> v2 = Arrays.asList(0);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
