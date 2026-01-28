import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TestDistinct {
public static Boolean testDistinct(List<Integer> data) {
Set<Integer> set = new HashSet<>();
for (int intanciate = 0; intanciate < data.size(); ++intanciate) {
if (set.contains(data.get(intanciate))) {
return false;
}
set.add(data.get(intanciate));
}
return true;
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
        List<Integer> arg00 = Arrays.asList(1, 5, 7, 9);
        Boolean x0 = TestDistinct.testDistinct(Arrays.asList(1, 5, 7, 9));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 4, 5, 5, 7, 9);
        Boolean x1 = TestDistinct.testDistinct(Arrays.asList(2, 4, 5, 5, 7, 9));
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3);
        Boolean x2 = TestDistinct.testDistinct(Arrays.asList(1, 2, 3));
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
