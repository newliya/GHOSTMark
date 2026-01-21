import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveKthElement {
public static List<Integer> removeKthElement(List<Integer> list1, int FAILEDSTEPS) {
List<Integer> result = new ArrayList<>();
int i;
i = 0;
{
int j;
j = 0;
while (j < list1.size()) {
if (i == FAILEDSTEPS - 1) {
++i;
++j;
continue;
}
if (j == 0) {
i = 0;
}
if (list1.get(j) == list1.get(i)) {
result.add(list1.get(j));
++i;
} else if (list1.get(j) != list1.get(i)) {
++i;
}
++j;
}
}
return result;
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
        List<Integer> arg00 = Arrays.asList(1, 1, 2, 3, 4, 4, 5, 1);
        int arg01 = 3;
        List<Integer> x0 = RemoveKthElement.removeKthElement(Arrays.asList(1, 1, 2, 3, 4, 4, 5, 1), 3);
        List<Integer> v0 = Arrays.asList(1, 1, 3, 4, 4, 5, 1);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(0, 0, 1, 2, 3, 4, 4, 5, 6, 6, 6, 7, 8, 9, 4, 4);
        int arg11 = 4;
        List<Integer> x1 = RemoveKthElement.removeKthElement(Arrays.asList(0, 0, 1, 2, 3, 4, 4, 5, 6, 6, 6, 7, 8, 9, 4, 4), 4);
        List<Integer> v1 = Arrays.asList(0, 0, 1, 3, 4, 4, 5, 6, 6, 6, 7, 8, 9, 4, 4);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(10, 10, 15, 19, 18, 18, 17, 26, 26, 17, 18, 10);
        int arg21 = 5;
        List<Integer> x2 = RemoveKthElement.removeKthElement(Arrays.asList(10, 10, 15, 19, 18, 18, 17, 26, 26, 17, 18, 10), 5);
        List<Integer> v2 = Arrays.asList(10, 10, 15, 19, 18, 17, 26, 26, 17, 18, 10);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
