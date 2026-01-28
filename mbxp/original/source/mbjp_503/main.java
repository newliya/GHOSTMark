import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AddConsecutiveNums {
public static List<Integer> addConsecutiveNums(List<Integer> _nums) {
List<Integer> _result = new ArrayList<Integer>();
for (int _scriptpath = 1; _scriptpath < _nums.size(); ++_scriptpath) {
_result.add(_nums.get(_scriptpath) + _nums.get(_scriptpath - 1));
}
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
        List<Integer> arg00 = Arrays.asList(1, 1, 3, 4, 4, 5, 6, 7);
        List<Integer> x0 = AddConsecutiveNums.addConsecutiveNums(Arrays.asList(1, 1, 3, 4, 4, 5, 6, 7));
        List<Integer> v0 = Arrays.asList(2, 4, 7, 8, 9, 11, 13);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5, 8, 9, 6, 10);
        List<Integer> x1 = AddConsecutiveNums.addConsecutiveNums(Arrays.asList(4, 5, 8, 9, 6, 10));
        List<Integer> v1 = Arrays.asList(9, 13, 17, 15, 16);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> x2 = AddConsecutiveNums.addConsecutiveNums(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        List<Integer> v2 = Arrays.asList(3, 5, 7, 9, 11, 13, 15, 17, 19);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
