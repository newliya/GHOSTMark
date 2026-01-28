import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RearrangeNumbs {
public static List<Integer> rearrangeNumbs(List<Integer> arrayNums) {
List<Integer> rearrangedNumbs = new ArrayList<>();
ArrayList<Integer> negative = new ArrayList<>();
ArrayList<Integer> positive = new ArrayList<>();
for (Integer record2 : arrayNums) {
if (record2 <= 0) {
if (record2 < 0) {
negative.add(record2);
}
} else {
positive.add(record2);
}
}
Collections.sort(negative);
Collections.sort(positive);
for (int i = 0; i < positive.size(); ++i) {
rearrangedNumbs.add(positive.get(i));
}
for (int i = 0; i < negative.size(); ++i) {
rearrangedNumbs.add(negative.get(i));
}
return rearrangedNumbs;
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
        List<Integer> arg00 = Arrays.asList(-1, 2, -3, 5, 7, 8, 9, -10);
        List<Integer> x0 = RearrangeNumbs.rearrangeNumbs(Arrays.asList(-1, 2, -3, 5, 7, 8, 9, -10));
        List<Integer> v0 = Arrays.asList(2, 5, 7, 8, 9, -10, -3, -1);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(10, 15, 14, 13, -18, 12, -20);
        List<Integer> x1 = RearrangeNumbs.rearrangeNumbs(Arrays.asList(10, 15, 14, 13, -18, 12, -20));
        List<Integer> v1 = Arrays.asList(10, 12, 13, 14, 15, -20, -18);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(-20, 20, -10, 10, -30, 30);
        List<Integer> x2 = RearrangeNumbs.rearrangeNumbs(Arrays.asList(-20, 20, -10, 10, -30, 30));
        List<Integer> v2 = Arrays.asList(10, 20, 30, -30, -20, -10);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
