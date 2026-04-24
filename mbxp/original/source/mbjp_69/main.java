import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsSublist {
public static Boolean isSublist(List<Integer> l, List<Integer> s) {
Iterator<Integer> cheng;
cheng = l.iterator();
int count;
count = 0;
for (; cheng.hasNext();) {
int i;
i = cheng.next();
++count;
for (int j = 0; j < s.size(); ++j) {
if (i == s.get(j)) break;
if (count == s.size()) return false;
}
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
        List<Integer> arg00 = Arrays.asList(2, 4, 3, 5, 7);
        List<Integer> arg01 = Arrays.asList(3, 7);
        Boolean x0 = IsSublist.isSublist(Arrays.asList(2, 4, 3, 5, 7), Arrays.asList(3, 7));
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 4, 3, 5, 7);
        List<Integer> arg11 = Arrays.asList(4, 3);
        Boolean x1 = IsSublist.isSublist(Arrays.asList(2, 4, 3, 5, 7), Arrays.asList(4, 3));
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 4, 3, 5, 7);
        List<Integer> arg21 = Arrays.asList(1, 6);
        Boolean x2 = IsSublist.isSublist(Arrays.asList(2, 4, 3, 5, 7), Arrays.asList(1, 6));
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
