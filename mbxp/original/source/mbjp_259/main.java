import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaximizeElements {
public static List<List<Integer>> maximizeElements(List<List<Integer>> TestTup1, List<List<Integer>> TestTup2) {
List<List<Integer>> Res = new ArrayList<>();
for (int I = 0; I < TestTup1.size(); ++I) {
List<Integer> Temp1;
Temp1 = TestTup1.get(I);
List<Integer> Temp2;
Temp2 = TestTup2.get(I);
List<Integer> Ans = new ArrayList<Integer>();
for (int J = 0; J < Temp1.size(); ++J) {
int Colnum;
Colnum = Temp1.get(J);
int Temp2x;
Temp2x = Temp2.get(J);
int Temp;
Temp = Math.max(Colnum, Temp2x);
Ans.add(Temp);
}
Res.add(Ans);
}
return Res;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 3), Arrays.asList(4, 5), Arrays.asList(2, 9), Arrays.asList(1, 10));
        List<List<Integer>> arg01 = Arrays.asList(Arrays.asList(6, 7), Arrays.asList(3, 9), Arrays.asList(1, 1), Arrays.asList(7, 3));
        List<List<Integer>> x0 = MaximizeElements.maximizeElements(Arrays.asList(Arrays.asList(1, 3), Arrays.asList(4, 5), Arrays.asList(2, 9), Arrays.asList(1, 10)), Arrays.asList(Arrays.asList(6, 7), Arrays.asList(3, 9), Arrays.asList(1, 1), Arrays.asList(7, 3)));
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(6, 7), Arrays.asList(4, 9), Arrays.asList(2, 9), Arrays.asList(7, 10));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(2, 4), Arrays.asList(5, 6), Arrays.asList(3, 10), Arrays.asList(2, 11));
        List<List<Integer>> arg11 = Arrays.asList(Arrays.asList(7, 8), Arrays.asList(4, 10), Arrays.asList(2, 2), Arrays.asList(8, 4));
        List<List<Integer>> x1 = MaximizeElements.maximizeElements(Arrays.asList(Arrays.asList(2, 4), Arrays.asList(5, 6), Arrays.asList(3, 10), Arrays.asList(2, 11)), Arrays.asList(Arrays.asList(7, 8), Arrays.asList(4, 10), Arrays.asList(2, 2), Arrays.asList(8, 4)));
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(7, 8), Arrays.asList(5, 10), Arrays.asList(3, 10), Arrays.asList(8, 11));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(3, 5), Arrays.asList(6, 7), Arrays.asList(4, 11), Arrays.asList(3, 12));
        List<List<Integer>> arg21 = Arrays.asList(Arrays.asList(8, 9), Arrays.asList(5, 11), Arrays.asList(3, 3), Arrays.asList(9, 5));
        List<List<Integer>> x2 = MaximizeElements.maximizeElements(Arrays.asList(Arrays.asList(3, 5), Arrays.asList(6, 7), Arrays.asList(4, 11), Arrays.asList(3, 12)), Arrays.asList(Arrays.asList(8, 9), Arrays.asList(5, 11), Arrays.asList(3, 3), Arrays.asList(9, 5)));
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(8, 9), Arrays.asList(6, 11), Arrays.asList(4, 11), Arrays.asList(9, 12));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
