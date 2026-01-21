import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AverageTuple {
public static List<Double> averageTuple(List<List<Integer>> _nums) {
int _count;
_count = _nums.get(0).size();
List<Double> _avg = new ArrayList<>(_count);
for (int _i = 0; _i < _count; ++_i) {
double _sum;
_sum = 0.0;
for (List<Integer> _merged : _nums) {
_sum += _merged.get(_i);
}
_avg.add(_sum / _nums.size());
}
return _avg;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(10, 10, 10, 12), Arrays.asList(30, 45, 56, 45), Arrays.asList(81, 80, 39, 32), Arrays.asList(1, 2, 3, 4));
        List<Double> x0 = AverageTuple.averageTuple(Arrays.asList(Arrays.asList(10, 10, 10, 12), Arrays.asList(30, 45, 56, 45), Arrays.asList(81, 80, 39, 32), Arrays.asList(1, 2, 3, 4)));
        List<Double> v0 = Arrays.asList(30.5, 34.25, 27.0, 23.25);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1, 1, -5), Arrays.asList(30, -15, 56), Arrays.asList(81, -60, -39), Arrays.asList(-10, 2, 3));
        List<Double> x1 = AverageTuple.averageTuple(Arrays.asList(Arrays.asList(1, 1, -5), Arrays.asList(30, -15, 56), Arrays.asList(81, -60, -39), Arrays.asList(-10, 2, 3)));
        List<Double> v1 = Arrays.asList(25.5, -18.0, 3.75);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(100, 100, 100, 120), Arrays.asList(300, 450, 560, 450), Arrays.asList(810, 800, 390, 320), Arrays.asList(10, 20, 30, 40));
        List<Double> x2 = AverageTuple.averageTuple(Arrays.asList(Arrays.asList(100, 100, 100, 120), Arrays.asList(300, 450, 560, 450), Arrays.asList(810, 800, 390, 320), Arrays.asList(10, 20, 30, 40)));
        List<Double> v2 = Arrays.asList(305.0, 342.5, 270.0, 232.5);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
