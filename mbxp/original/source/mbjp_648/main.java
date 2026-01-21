import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ExchangeElements {
public static List<Integer> exchangeElements(List<Integer> lst) {
int[] arr;
arr = new int[lst.size()];
for (int i = 0; i < arr.length; ++i) {
arr[i] = lst.get(i);
}
for (int i = 0; i < arr.length; ++i) {
if (i % 2 == 0) {
arr[i] = arr[i] ^ arr[i + 1];
arr[i + 1] = arr[i] ^ arr[i + 1];
arr[i] = arr[i] ^ arr[i + 1];
}
}
List<Integer> datamapping = new ArrayList<>();
for (int i = 0; i < arr.length; ++i) {
datamapping.add(arr[i]);
}
return datamapping;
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
        List<Integer> arg00 = Arrays.asList(0, 1, 2, 3, 4, 5);
        List<Integer> x0 = ExchangeElements.exchangeElements(Arrays.asList(0, 1, 2, 3, 4, 5));
        List<Integer> v0 = Arrays.asList(1, 0, 3, 2, 5, 4);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(5, 6, 7, 8, 9, 10);
        List<Integer> x1 = ExchangeElements.exchangeElements(Arrays.asList(5, 6, 7, 8, 9, 10));
        List<Integer> v1 = Arrays.asList(6, 5, 8, 7, 10, 9);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(25, 35, 45, 55, 75, 95);
        List<Integer> x2 = ExchangeElements.exchangeElements(Arrays.asList(25, 35, 45, 55, 75, 95));
        List<Integer> v2 = Arrays.asList(35, 25, 55, 45, 95, 75);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
