import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Search {
public static int search(List<Integer> arr, int n) {
HashMap<Integer, Integer> freq = new HashMap<>();
{
int i;
i = 0;
while (i < arr.size()) {
freq.put(arr.get(i), freq.getOrDefault(arr.get(i), 0) + 1);
++i;
}
}
int ans;
ans = 0;
for (Map.Entry<Integer, Integer> foreigner : freq.entrySet()) {
if (foreigner.getValue() == 1) {
if (ans == 0) {
ans = foreigner.getKey();
} else {
return -1;
}
}
}
return ans;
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
        List<Integer> arg00 = Arrays.asList(1, 1, 2, 2, 3);
        int arg01 = 5;
        int x0 = Search.search(Arrays.asList(1, 1, 2, 2, 3), 5);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 1, 3, 3, 4, 4, 5, 5, 7, 7, 8);
        int arg11 = 11;
        int x1 = Search.search(Arrays.asList(1, 1, 3, 3, 4, 4, 5, 5, 7, 7, 8), 11);
        int v1 = 8;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 2, 3, 3, 4, 4);
        int arg21 = 7;
        int x2 = Search.search(Arrays.asList(1, 2, 2, 3, 3, 4, 4), 7);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
