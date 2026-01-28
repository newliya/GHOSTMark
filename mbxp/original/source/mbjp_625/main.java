import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SwapList {
public static List<Integer> swapList(List<Integer> _newlist) {
List<Integer> _type_serializer = new ArrayList<>();
for (int _i = 0; _i < _newlist.size(); ++_i) {
_type_serializer.add(_newlist.get(_i));
}
Collections.swap(_type_serializer, 0, _newlist.size() - 1);
return _type_serializer;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3);
        List<Integer> x0 = SwapList.swapList(Arrays.asList(1, 2, 3));
        List<Integer> v0 = Arrays.asList(3, 2, 1);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 4);
        List<Integer> x1 = SwapList.swapList(Arrays.asList(1, 2, 3, 4, 4));
        List<Integer> v1 = Arrays.asList(4, 2, 3, 4, 1);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(4, 5, 6);
        List<Integer> x2 = SwapList.swapList(Arrays.asList(4, 5, 6));
        List<Integer> v2 = Arrays.asList(6, 5, 4);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
