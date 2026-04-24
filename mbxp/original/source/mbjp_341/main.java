import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SetToTuple {
public static List<Integer> setToTuple(HashSet<Integer> s) {
ArrayList<Integer> rt = new ArrayList<>();
for (Integer tLSDHEDSSWITHAES128CBCSHA : s) {
rt.add(tLSDHEDSSWITHAES128CBCSHA);
}
Collections.sort(rt);
return rt;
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
        HashSet<Integer> arg00 = new HashSet(){{add(1);add(2);add(3);add(4);add(5);}};
        List<Integer> x0 = SetToTuple.setToTuple(new HashSet(){{add(1);add(2);add(3);add(4);add(5);}});
        List<Integer> v0 = Arrays.asList(1, 2, 3, 4, 5);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        HashSet<Integer> arg10 = new HashSet(){{add(6);add(7);add(8);add(9);add(10);add(11);}};
        List<Integer> x1 = SetToTuple.setToTuple(new HashSet(){{add(6);add(7);add(8);add(9);add(10);add(11);}});
        List<Integer> v1 = Arrays.asList(6, 7, 8, 9, 10, 11);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        HashSet<Integer> arg20 = new HashSet(){{add(12);add(13);add(14);add(15);add(16);}};
        List<Integer> x2 = SetToTuple.setToTuple(new HashSet(){{add(12);add(13);add(14);add(15);add(16);}});
        List<Integer> v2 = Arrays.asList(12, 13, 14, 15, 16);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
