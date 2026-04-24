import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SmallestNum {
public static int smallestNum(List<Integer> Xs) {
if (Xs == null || Xs.isEmpty()) {
return 0;
}
int Min;
Min = Integer.MAX_VALUE;
String Str;
Str = "1";
for (int Intance = 0; Intance < Xs.size(); ++Intance) {
int Res;
Res = Integer.parseInt(Xs.get(Intance).toString());
if (Res < Min) {
Min = Res;
}
}
return Min;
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
        List<Integer> arg00 = Arrays.asList(10, 20, 1, 45, 99);
        int x0 = SmallestNum.smallestNum(Arrays.asList(10, 20, 1, 45, 99));
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3);
        int x1 = SmallestNum.smallestNum(Arrays.asList(1, 2, 3));
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(45, 46, 50, 60);
        int x2 = SmallestNum.smallestNum(Arrays.asList(45, 46, 50, 60));
        int v2 = 45;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
