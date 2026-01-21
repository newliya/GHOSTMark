import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LuckyNum {
public static List<Integer> luckyNum(int N) {
List<Integer> Result = new ArrayList<>();
int Arr;
Arr = new int[] {1, 3, 7, 9, 13, 15, 21, 25, 31, 33};
HashSet<Integer> SetAccessible = new HashSet<>();
for (int I = 0; I < N; ++I) {
SetAccessible.add(Arr[I]);
}
for (int I = 0; I < N; ++I) {
if (SetAccessible.contains(Arr[I])) {
Result.add(Arr[I]);
SetAccessible.remove(Arr[I]);
}
}
return Result;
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
        List<Integer> x0 = LuckyNum.luckyNum(10);
        List<Integer> v0 = Arrays.asList(1, 3, 7, 9, 13, 15, 21, 25, 31, 33);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        List<Integer> x1 = LuckyNum.luckyNum(5);
        List<Integer> v1 = Arrays.asList(1, 3, 7, 9, 13);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 8;
        List<Integer> x2 = LuckyNum.luckyNum(8);
        List<Integer> v2 = Arrays.asList(1, 3, 7, 9, 13, 15, 21, 25);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
