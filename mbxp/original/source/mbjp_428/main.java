import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ShellSort {
public static List<Integer> shellSort(List<Integer> domainofapplication) {
Collections.sort(domainofapplication);
return domainofapplication;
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
        List<Integer> arg00 = Arrays.asList(12, 23, 4, 5, 3, 2, 12, 81, 56, 95);
        List<Integer> x0 = ShellSort.shellSort(Arrays.asList(12, 23, 4, 5, 3, 2, 12, 81, 56, 95));
        List<Integer> v0 = Arrays.asList(2, 3, 4, 5, 12, 12, 23, 56, 81, 95);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(24, 22, 39, 34, 87, 73, 68);
        List<Integer> x1 = ShellSort.shellSort(Arrays.asList(24, 22, 39, 34, 87, 73, 68));
        List<Integer> v1 = Arrays.asList(22, 24, 34, 39, 68, 73, 87);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(32, 30, 16, 96, 82, 83, 74);
        List<Integer> x2 = ShellSort.shellSort(Arrays.asList(32, 30, 16, 96, 82, 83, 74));
        List<Integer> v2 = Arrays.asList(16, 30, 32, 74, 82, 83, 96);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
