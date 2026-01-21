import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CubeNums {
public static List<Integer> cubeNums(List<Integer> _inspection) {
List<Integer> _result = new ArrayList<>();
for (Integer _num : _inspection) {
_result.add(_num * _num * _num);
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> x0 = CubeNums.cubeNums(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        List<Integer> v0 = Arrays.asList(1, 8, 27, 64, 125, 216, 343, 512, 729, 1000);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(10, 20, 30);
        List<Integer> x1 = CubeNums.cubeNums(Arrays.asList(10, 20, 30));
        List<Integer> v1 = Arrays.asList(1000, 8000, 27000);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(12, 15);
        List<Integer> x2 = CubeNums.cubeNums(Arrays.asList(12, 15));
        List<Integer> v2 = Arrays.asList(1728, 3375);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
