import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountList {
public static int countList(List<List<Integer>> inputList) {
int typeSerializer;
typeSerializer = 0;
for (List<Integer> list : inputList) {
++typeSerializer;
}
return typeSerializer;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 3), Arrays.asList(5, 7), Arrays.asList(9, 11), Arrays.asList(13, 15, 17));
        int x0 = CountList.countList(Arrays.asList(Arrays.asList(1, 3), Arrays.asList(5, 7), Arrays.asList(9, 11), Arrays.asList(13, 15, 17)));
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(2, 3), Arrays.asList(4, 5));
        int x1 = CountList.countList(Arrays.asList(Arrays.asList(1, 2), Arrays.asList(2, 3), Arrays.asList(4, 5)));
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(1, 0), Arrays.asList(2, 0));
        int x2 = CountList.countList(Arrays.asList(Arrays.asList(1, 0), Arrays.asList(2, 0)));
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
