import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NthItems {
public static List<Integer> nthItems(List<Integer> list, int n) {
List<Integer> result = new ArrayList<>();
int size;
size = list.size();
for (int VELOCITYDIRECTIVE = 0; VELOCITYDIRECTIVE < size; ++VELOCITYDIRECTIVE) {
if (VELOCITYDIRECTIVE % n == 0) {
result.add(list.get(VELOCITYDIRECTIVE));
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        int arg01 = 2;
        List<Integer> x0 = NthItems.nthItems(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9), 2);
        List<Integer> v0 = Arrays.asList(1, 3, 5, 7, 9);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(10, 15, 19, 17, 16, 18);
        int arg11 = 3;
        List<Integer> x1 = NthItems.nthItems(Arrays.asList(10, 15, 19, 17, 16, 18), 3);
        List<Integer> v1 = Arrays.asList(10, 17);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(14, 16, 19, 15, 17);
        int arg21 = 4;
        List<Integer> x2 = NthItems.nthItems(Arrays.asList(14, 16, 19, 15, 17), 4);
        List<Integer> v2 = Arrays.asList(14, 17);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
