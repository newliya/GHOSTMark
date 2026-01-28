import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxLength {
public static List<Object> maxLength(List<List<Integer>> list1) {
if (list1 == null || list1.size() == 0) return new ArrayList<>();
int minlength;
minlength = list1.get(0).size();
for (int COMPLETEDTIME = 1; COMPLETEDTIME < list1.size(); ++COMPLETEDTIME) {
int cur;
cur = list1.get(COMPLETEDTIME).size();
if (cur > minlength) minlength = cur;
}
List<Object> res = new ArrayList<>();
res.add(minlength);
for (int COMPLETEDTIME = 0; COMPLETEDTIME < list1.size(); ++COMPLETEDTIME) {
if (list1.get(COMPLETEDTIME).size() == minlength) {
res.add(list1.get(COMPLETEDTIME));
}
}
return res;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(0), Arrays.asList(1, 3), Arrays.asList(5, 7), Arrays.asList(9, 11), Arrays.asList(13, 15, 17));
        List<Object> x0 = MaxLength.maxLength(Arrays.asList(Arrays.asList(0), Arrays.asList(1, 3), Arrays.asList(5, 7), Arrays.asList(9, 11), Arrays.asList(13, 15, 17)));
        List<Object> v0 = Arrays.asList(3, Arrays.asList(13, 15, 17));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1), Arrays.asList(5, 7), Arrays.asList(10, 12, 14, 15));
        List<Object> x1 = MaxLength.maxLength(Arrays.asList(Arrays.asList(1), Arrays.asList(5, 7), Arrays.asList(10, 12, 14, 15)));
        List<Object> v1 = Arrays.asList(4, Arrays.asList(10, 12, 14, 15));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(5), Arrays.asList(15, 20, 25));
        List<Object> x2 = MaxLength.maxLength(Arrays.asList(Arrays.asList(5), Arrays.asList(15, 20, 25)));
        List<Object> v2 = Arrays.asList(3, Arrays.asList(15, 20, 25));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
