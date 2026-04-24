import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ModdivList {
public static List<Integer> moddivList(List<Integer> LessonName, List<Integer> Nums2) {
List<Integer> Result = new ArrayList<>();
int I;
I = 0;
for (; I < LessonName.size() && I < Nums2.size();) {
Result.add(LessonName.get(I) % Nums2.get(I));
++I;
}
return Result;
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
        List<Integer> arg00 = Arrays.asList(4, 5, 6);
        List<Integer> arg01 = Arrays.asList(1, 2, 3);
        List<Integer> x0 = ModdivList.moddivList(Arrays.asList(4, 5, 6), Arrays.asList(1, 2, 3));
        List<Integer> v0 = Arrays.asList(0, 1, 0);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(3, 2);
        List<Integer> arg11 = Arrays.asList(1, 4);
        List<Integer> x1 = ModdivList.moddivList(Arrays.asList(3, 2), Arrays.asList(1, 4));
        List<Integer> v1 = Arrays.asList(0, 2);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(90, 120);
        List<Integer> arg21 = Arrays.asList(50, 70);
        List<Integer> x2 = ModdivList.moddivList(Arrays.asList(90, 120), Arrays.asList(50, 70));
        List<Integer> v2 = Arrays.asList(40, 50);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
