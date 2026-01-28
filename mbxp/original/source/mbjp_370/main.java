import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FloatSort {
public static List<List<String>> floatSort(List<List<String>> _dssat45) {
_dssat45.sort((_a, _b) -> {
if (Double.parseDouble(_a.get(1)) <= Double.parseDouble(_b.get(1))) {
if (Double.parseDouble(_a.get(1)) < Double.parseDouble(_b.get(1))) {
return 1;
} else {
return 0;
}
} else {
return -1;
}
});
return _dssat45;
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
        List<List<String>> arg00 = Arrays.asList(Arrays.asList("item1", "12.20"), Arrays.asList("item2", "15.10"), Arrays.asList("item3", "24.5"));
        List<List<String>> x0 = FloatSort.floatSort(Arrays.asList(Arrays.asList("item1", "12.20"), Arrays.asList("item2", "15.10"), Arrays.asList("item3", "24.5")));
        List<List<String>> v0 = Arrays.asList(Arrays.asList("item3", "24.5"), Arrays.asList("item2", "15.10"), Arrays.asList("item1", "12.20"));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<String>> arg10 = Arrays.asList(Arrays.asList("item1", "15"), Arrays.asList("item2", "10"), Arrays.asList("item3", "20"));
        List<List<String>> x1 = FloatSort.floatSort(Arrays.asList(Arrays.asList("item1", "15"), Arrays.asList("item2", "10"), Arrays.asList("item3", "20")));
        List<List<String>> v1 = Arrays.asList(Arrays.asList("item3", "20"), Arrays.asList("item1", "15"), Arrays.asList("item2", "10"));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<String>> arg20 = Arrays.asList(Arrays.asList("item1", "5"), Arrays.asList("item2", "10"), Arrays.asList("item3", "14"));
        List<List<String>> x2 = FloatSort.floatSort(Arrays.asList(Arrays.asList("item1", "5"), Arrays.asList("item2", "10"), Arrays.asList("item3", "14")));
        List<List<String>> v2 = Arrays.asList(Arrays.asList("item3", "14"), Arrays.asList("item2", "10"), Arrays.asList("item1", "5"));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
