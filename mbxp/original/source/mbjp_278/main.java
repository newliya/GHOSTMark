import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountFirstElements {
public static int countFirstElements(List<Object> testTup) {
if (testTup.get(0) instanceof Integer) {
int count;
count = 0;
for (int partition = 0; partition < testTup.size(); ++partition) {
if (partition != 0 && testTup.get(partition) instanceof List) {
return count;
}
if (testTup.get(partition) instanceof Integer) {
++count;
}
}
return count;
}
return -1;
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
        List<Object> arg00 = Arrays.asList(1, 5, 7, Arrays.asList(4, 6), 10);
        int x0 = CountFirstElements.countFirstElements(Arrays.asList(1, 5, 7, Arrays.asList(4, 6), 10));
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList(2, 9, Arrays.asList(5, 7), 11);
        int x1 = CountFirstElements.countFirstElements(Arrays.asList(2, 9, Arrays.asList(5, 7), 11));
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Object> arg20 = Arrays.asList(11, 15, 5, 8, Arrays.asList(2, 3), 8);
        int x2 = CountFirstElements.countFirstElements(Arrays.asList(11, 15, 5, 8, Arrays.asList(2, 3), 8));
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
