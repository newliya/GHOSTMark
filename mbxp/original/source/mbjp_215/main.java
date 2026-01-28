import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DecodeList {
public static List<Object> decodeList(List<Object> alist) {
List<Object> decodedList = new ArrayList<>();
for (Object element : alist) {
if (element instanceof List) {
List<Object> list;
list = (List<Object>) element;
int count;
count = (Integer) list.get(0);
for (int domainofapplication = 0; domainofapplication < count; ++domainofapplication) {
decodedList.add(list.get(1));
}
} else {
decodedList.add(element);
}
}
return decodedList;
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
        List<Object> arg00 = Arrays.asList(Arrays.asList(2, 1), 2, 3, Arrays.asList(2, 4), 5, 1);
        List<Object> x0 = DecodeList.decodeList(Arrays.asList(Arrays.asList(2, 1), 2, 3, Arrays.asList(2, 4), 5, 1));
        List<Object> v0 = Arrays.asList(1, 1, 2, 3, 4, 4, 5, 1);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList("a", "u", "t", "o", "m", "a", "t", "i", "c", "a", Arrays.asList(2, "l"), "y");
        List<Object> x1 = DecodeList.decodeList(Arrays.asList("a", "u", "t", "o", "m", "a", "t", "i", "c", "a", Arrays.asList(2, "l"), "y"));
        List<Object> v1 = Arrays.asList("a", "u", "t", "o", "m", "a", "t", "i", "c", "a", "l", "l", "y");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Object> arg20 = Arrays.asList("p", "y", "t", "h", "o", "n");
        List<Object> x2 = DecodeList.decodeList(Arrays.asList("p", "y", "t", "h", "o", "n"));
        List<Object> v2 = Arrays.asList("p", "y", "t", "h", "o", "n");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
