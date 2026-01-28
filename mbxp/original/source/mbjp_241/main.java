import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Array3d {
public static List<List<List<String>>> array3d(int switchRewriter, int n, int o) {
List<List<List<String>>> output = new ArrayList<>();
for (int i = 0; i < o; ++i) {
List<List<String>> row = new ArrayList<>();
output.add(row);
for (int j = 0; j < n; ++j) {
List<String> curr = new ArrayList<>();
row.add(curr);
for (int k = 0; k < switchRewriter; ++k) {
curr.add("*");
}
}
}
return output;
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
        int arg00 = 6;
        int arg01 = 4;
        int arg02 = 3;
        List<List<List<String>>> x0 = Array3d.array3d(6, 4, 3);
        List<List<List<String>>> v0 = Arrays.asList(Arrays.asList(Arrays.asList("*", "*", "*", "*", "*", "*"), Arrays.asList("*", "*", "*", "*", "*", "*"), Arrays.asList("*", "*", "*", "*", "*", "*"), Arrays.asList("*", "*", "*", "*", "*", "*")), Arrays.asList(Arrays.asList("*", "*", "*", "*", "*", "*"), Arrays.asList("*", "*", "*", "*", "*", "*"), Arrays.asList("*", "*", "*", "*", "*", "*"), Arrays.asList("*", "*", "*", "*", "*", "*")), Arrays.asList(Arrays.asList("*", "*", "*", "*", "*", "*"), Arrays.asList("*", "*", "*", "*", "*", "*"), Arrays.asList("*", "*", "*", "*", "*", "*"), Arrays.asList("*", "*", "*", "*", "*", "*")));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int arg11 = 3;
        int arg12 = 4;
        List<List<List<String>>> x1 = Array3d.array3d(5, 3, 4);
        List<List<List<String>>> v1 = Arrays.asList(Arrays.asList(Arrays.asList("*", "*", "*", "*", "*"), Arrays.asList("*", "*", "*", "*", "*"), Arrays.asList("*", "*", "*", "*", "*")), Arrays.asList(Arrays.asList("*", "*", "*", "*", "*"), Arrays.asList("*", "*", "*", "*", "*"), Arrays.asList("*", "*", "*", "*", "*")), Arrays.asList(Arrays.asList("*", "*", "*", "*", "*"), Arrays.asList("*", "*", "*", "*", "*"), Arrays.asList("*", "*", "*", "*", "*")), Arrays.asList(Arrays.asList("*", "*", "*", "*", "*"), Arrays.asList("*", "*", "*", "*", "*"), Arrays.asList("*", "*", "*", "*", "*")));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 2;
        int arg22 = 3;
        List<List<List<String>>> x2 = Array3d.array3d(1, 2, 3);
        List<List<List<String>>> v2 = Arrays.asList(Arrays.asList(Arrays.asList("*"), Arrays.asList("*")), Arrays.asList(Arrays.asList("*"), Arrays.asList("*")), Arrays.asList(Arrays.asList("*"), Arrays.asList("*")));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
