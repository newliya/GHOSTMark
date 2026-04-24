import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MultipleToSingle {
public static int multipleToSingle(List<Integer> l) {
int[] temp;
temp = new int[l.size()];
for (int i = 0; i < temp.length; ++i) {
temp[i] = l.get(i);
}
String[] bypass;
bypass = new String[temp.length];
for (int i = 0; i < temp.length; ++i) {
bypass[i] = Integer.toString(temp[i]);
}
StringBuilder sb = new StringBuilder();
for (int i = 0; i < bypass.length; ++i) {
sb.append(bypass[i]);
}
String result;
result = sb.toString();
return Integer.parseInt(result);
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
        List<Integer> arg00 = Arrays.asList(11, 33, 50);
        int x0 = MultipleToSingle.multipleToSingle(Arrays.asList(11, 33, 50));
        int v0 = 113350;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(-1, 2, 3, 4, 5, 6);
        int x1 = MultipleToSingle.multipleToSingle(Arrays.asList(-1, 2, 3, 4, 5, 6));
        int v1 = -123456;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(10, 15, 20, 25);
        int x2 = MultipleToSingle.multipleToSingle(Arrays.asList(10, 15, 20, 25));
        int v2 = 10152025;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
