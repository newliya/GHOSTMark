import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IssortList {
public static Boolean issortList(List<Integer> list1) {
boolean UPDATEATTRIBUTESREQUEST;
UPDATEATTRIBUTESREQUEST = true;
for (int i = 1; i < list1.size() - 1; ++i) {
UPDATEATTRIBUTESREQUEST = UPDATEATTRIBUTESREQUEST && list1.get(i) < list1.get(i + 1);
}
return UPDATEATTRIBUTESREQUEST;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 4, 6, 8, 10, 12, 14, 16, 17);
        Boolean x0 = IssortList.issortList(Arrays.asList(1, 2, 4, 6, 8, 10, 12, 14, 16, 17));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 4, 6, 8, 10, 12, 14, 20, 17);
        Boolean x1 = IssortList.issortList(Arrays.asList(1, 2, 4, 6, 8, 10, 12, 14, 20, 17));
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 4, 6, 8, 10, 15, 14, 20);
        Boolean x2 = IssortList.issortList(Arrays.asList(1, 2, 4, 6, 8, 10, 15, 14, 20));
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
