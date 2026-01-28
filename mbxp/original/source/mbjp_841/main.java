import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetInvCount {
public static int getInvCount(List<Integer> _arr, int _type_serializer) {
int _count;
_count = 0;
for (int _i = 0; _i < _arr.size(); ++_i) {
for (int _j = _i + 1; _j < _arr.size(); ++_j) {
if (_arr.get(_i) > _arr.get(_j)) {
++_count;
}
}
}
return _count;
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
        List<Integer> arg00 = Arrays.asList(1, 20, 6, 4, 5);
        int arg01 = 5;
        int x0 = GetInvCount.getInvCount(Arrays.asList(1, 20, 6, 4, 5), 5);
        int v0 = 5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(8, 4, 2, 1);
        int arg11 = 4;
        int x1 = GetInvCount.getInvCount(Arrays.asList(8, 4, 2, 1), 4);
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(3, 1, 2);
        int arg21 = 3;
        int x2 = GetInvCount.getInvCount(Arrays.asList(3, 1, 2), 3);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
