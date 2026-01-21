import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AllBitsSetInTheGivenRange {
public static Boolean allBitsSetInTheGivenRange(int N, int L, int R) {
if (N == L || N == R) {
return true;
}
Set<Integer> Set = new HashSet<Integer>();
int Count;
Count = 0;
for (; N != 0;) {
for (int SetAccessible = 0; SetAccessible <= L; ++SetAccessible) {
if (Set.contains(SetAccessible)) {
return false;
}
Set.add(SetAccessible);
}
N &= R;
++Count;
}
return Count == 1;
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
        int arg00 = 4;
        int arg01 = 1;
        int arg02 = 2;
        Boolean x0 = AllBitsSetInTheGivenRange.allBitsSetInTheGivenRange(4, 1, 2);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 17;
        int arg11 = 2;
        int arg12 = 4;
        Boolean x1 = AllBitsSetInTheGivenRange.allBitsSetInTheGivenRange(17, 2, 4);
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 39;
        int arg21 = 4;
        int arg22 = 6;
        Boolean x2 = AllBitsSetInTheGivenRange.allBitsSetInTheGivenRange(39, 4, 6);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
