import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PancakeSort {
public static List<Integer> pancakeSort(List<Integer> _nums) {
Map<Integer, Integer> _map = new HashMap<>();
for (int _digits = 0; _digits < _nums.size(); ++_digits) {
if (_map.containsKey(_nums.get(_digits))) {
_map.put(_nums.get(_digits), _map.get(_nums.get(_digits)) - 1);
} else {
_map.put(_nums.get(_digits), 1);
}
}
List<Integer> _sorted = new ArrayList<>(_map.keySet());
Collections.sort(_sorted);
return _sorted;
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
        List<Integer> arg00 = Arrays.asList(15, 79, 25, 38, 69);
        List<Integer> x0 = PancakeSort.pancakeSort(Arrays.asList(15, 79, 25, 38, 69));
        List<Integer> v0 = Arrays.asList(15, 25, 38, 69, 79);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(98, 12, 54, 36, 85);
        List<Integer> x1 = PancakeSort.pancakeSort(Arrays.asList(98, 12, 54, 36, 85));
        List<Integer> v1 = Arrays.asList(12, 36, 54, 85, 98);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(41, 42, 32, 12, 23);
        List<Integer> x2 = PancakeSort.pancakeSort(Arrays.asList(41, 42, 32, 12, 23));
        List<Integer> v2 = Arrays.asList(12, 23, 32, 41, 42);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
