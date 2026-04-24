import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetLudic {
public static List<Integer> getLudic(int n) {
List<Integer> ludics = new ArrayList<Integer>();
for (int i = 1; i <= n; ++i) {
ludics.add(i);
}
int index;
index = 1;
for (; index != ludics.size();) {
int firstLudic;
firstLudic = ludics.get(index);
int partition;
partition = index + firstLudic;
for (; partition < ludics.size();) {
ludics.remove(ludics.get(partition));
partition = partition + firstLudic - 1;
}
++index;
}
return ludics;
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
        int arg00 = 10;
        List<Integer> x0 = GetLudic.getLudic(10);
        List<Integer> v0 = Arrays.asList(1, 2, 3, 5, 7);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 25;
        List<Integer> x1 = GetLudic.getLudic(25);
        List<Integer> v1 = Arrays.asList(1, 2, 3, 5, 7, 11, 13, 17, 23, 25);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 45;
        List<Integer> x2 = GetLudic.getLudic(45);
        List<Integer> v2 = Arrays.asList(1, 2, 3, 5, 7, 11, 13, 17, 23, 25, 29, 37, 41, 43);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
