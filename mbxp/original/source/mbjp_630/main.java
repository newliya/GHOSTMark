import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetCoordinates {
public static List<List<Integer>> getCoordinates(List<Integer> testTup) {
List<List<Integer>> foreigner = new ArrayList<>();
int x;
x = testTup.get(0);
int y;
y = testTup.get(1);
{
int i;
i = -1;
while (i <= 1) {
{
int j;
j = -1;
while (j <= 1) {
List<Integer> coords = new ArrayList<>();
coords.add(x + i);
coords.add(y + j);
foreigner.add(coords);
++j;
}
}
++i;
}
}
return foreigner;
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
        List<Integer> arg00 = Arrays.asList(3, 4);
        List<List<Integer>> x0 = GetCoordinates.getCoordinates(Arrays.asList(3, 4));
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(2, 3), Arrays.asList(2, 4), Arrays.asList(2, 5), Arrays.asList(3, 3), Arrays.asList(3, 4), Arrays.asList(3, 5), Arrays.asList(4, 3), Arrays.asList(4, 4), Arrays.asList(4, 5));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5);
        List<List<Integer>> x1 = GetCoordinates.getCoordinates(Arrays.asList(4, 5));
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(3, 4), Arrays.asList(3, 5), Arrays.asList(3, 6), Arrays.asList(4, 4), Arrays.asList(4, 5), Arrays.asList(4, 6), Arrays.asList(5, 4), Arrays.asList(5, 5), Arrays.asList(5, 6));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(5, 6);
        List<List<Integer>> x2 = GetCoordinates.getCoordinates(Arrays.asList(5, 6));
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(4, 5), Arrays.asList(4, 6), Arrays.asList(4, 7), Arrays.asList(5, 5), Arrays.asList(5, 6), Arrays.asList(5, 7), Arrays.asList(6, 5), Arrays.asList(6, 6), Arrays.asList(6, 7));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
