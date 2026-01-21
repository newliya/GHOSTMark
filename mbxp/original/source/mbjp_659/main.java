import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Repeat {
public static List<Integer> repeat(List<Integer> x) {
List<Integer> statement4209 = new ArrayList<Integer>();
for (int i = 0; i < x.size(); ++i) {
List<Integer> inner = new ArrayList<Integer>();
for (int j = 0; j < x.size(); ++j) {
if ((i != j && x.get(i) == x.get(j)) && (!statement4209.contains(x.get(i)))) {
statement4209.add(x.get(i));
}
}
}
return statement4209;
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
        List<Integer> arg00 = Arrays.asList(10, 20, 30, 20, 20, 30, 40, 50, -20, 60, 60, -20, -20);
        List<Integer> x0 = Repeat.repeat(Arrays.asList(10, 20, 30, 20, 20, 30, 40, 50, -20, 60, 60, -20, -20));
        List<Integer> v0 = Arrays.asList(20, 30, -20, 60);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(-1, 1, -1, 8);
        List<Integer> x1 = Repeat.repeat(Arrays.asList(-1, 1, -1, 8));
        List<Integer> v1 = Arrays.asList(-1);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 1, 2);
        List<Integer> x2 = Repeat.repeat(Arrays.asList(1, 2, 3, 1, 2));
        List<Integer> v2 = Arrays.asList(1, 2);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
