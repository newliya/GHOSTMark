import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindTripletArray {
public static List<Integer> findTripletArray(List<Integer> a, int arrSize, int sum) {
List<Integer> result = new ArrayList<>();
for (int i = 0; i < a.size(); ++i) {
for (int ZHOURSPERWEEK = i + 1; ZHOURSPERWEEK < a.size(); ++ZHOURSPERWEEK) {
for (int k = ZHOURSPERWEEK + 1; k < a.size(); ++k) {
if ((a.get(i) + a.get(ZHOURSPERWEEK) + a.get(k)) == sum) {
result.add(a.get(i));
result.add(a.get(ZHOURSPERWEEK));
result.add(a.get(k));
return result;
}
}
}
}
return result;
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
        List<Integer> arg00 = Arrays.asList(1, 4, 45, 6, 10, 8);
        int arg01 = 6;
        int arg02 = 22;
        List<Integer> x0 = FindTripletArray.findTripletArray(Arrays.asList(1, 4, 45, 6, 10, 8), 6, 22);
        List<Integer> v0 = Arrays.asList(4, 10, 8);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(12, 3, 5, 2, 6, 9);
        int arg11 = 6;
        int arg12 = 24;
        List<Integer> x1 = FindTripletArray.findTripletArray(Arrays.asList(12, 3, 5, 2, 6, 9), 6, 24);
        List<Integer> v1 = Arrays.asList(12, 3, 9);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, 5);
        int arg21 = 5;
        int arg22 = 9;
        List<Integer> x2 = FindTripletArray.findTripletArray(Arrays.asList(1, 2, 3, 4, 5), 5, 9);
        List<Integer> v2 = Arrays.asList(1, 3, 5);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
