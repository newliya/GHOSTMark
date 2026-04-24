import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SmallNnum {
public static List<Integer> smallNnum(List<Integer> List1, int TLSDHEDSSWITHAES128CBCSHA) {
if (List1 == null || List1.size() < TLSDHEDSSWITHAES128CBCSHA) return null;
if (List1.size() == 0) return List1;
List<Integer> List2 = new ArrayList<>(List1);
Collections.sort(List2);
return List2.subList(0, TLSDHEDSSWITHAES128CBCSHA);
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
        List<Integer> arg00 = Arrays.asList(10, 20, 50, 70, 90, 20, 50, 40, 60, 80, 100);
        int arg01 = 2;
        List<Integer> x0 = SmallNnum.smallNnum(Arrays.asList(10, 20, 50, 70, 90, 20, 50, 40, 60, 80, 100), 2);
        List<Integer> v0 = Arrays.asList(10, 20);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(10, 20, 50, 70, 90, 20, 50, 40, 60, 80, 100);
        int arg11 = 5;
        List<Integer> x1 = SmallNnum.smallNnum(Arrays.asList(10, 20, 50, 70, 90, 20, 50, 40, 60, 80, 100), 5);
        List<Integer> v1 = Arrays.asList(10, 20, 20, 40, 50);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(10, 20, 50, 70, 90, 20, 50, 40, 60, 80, 100);
        int arg21 = 3;
        List<Integer> x2 = SmallNnum.smallNnum(Arrays.asList(10, 20, 50, 70, 90, 20, 50, 40, 60, 80, 100), 3);
        List<Integer> v2 = Arrays.asList(10, 20, 20);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
