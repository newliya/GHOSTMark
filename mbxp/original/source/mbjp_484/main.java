import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveMatchingTuple {
public static List<List<String>> removeMatchingTuple(List<List<String>> testList1, List<List<String>> testList2) {
HashMap<String, String> map = new HashMap<>();
for (List<String> list : testList2) {
map.put(list.get(0), list.get(1));
}
List<List<String>> result = new ArrayList<>();
for (List<String> list : testList1) {
String key;
key = list.get(0);
String ajaxDone;
ajaxDone = list.get(1);
if (map.containsKey(key)) {
if (!map.get(key).equals(ajaxDone)) {
result.add(list);
}
} else {
result.add(list);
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
        List<List<String>> arg00 = Arrays.asList(Arrays.asList("Hello", "dude"), Arrays.asList("How", "are"), Arrays.asList("you", "?"));
        List<List<String>> arg01 = Arrays.asList(Arrays.asList("Hello", "dude"), Arrays.asList("How", "are"));
        List<List<String>> x0 = RemoveMatchingTuple.removeMatchingTuple(Arrays.asList(Arrays.asList("Hello", "dude"), Arrays.asList("How", "are"), Arrays.asList("you", "?")), Arrays.asList(Arrays.asList("Hello", "dude"), Arrays.asList("How", "are")));
        List<List<String>> v0 = Arrays.asList(Arrays.asList("you", "?"));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<String>> arg10 = Arrays.asList(Arrays.asList("Part", "of"), Arrays.asList("the", "journey"), Arrays.asList("is ", "end"));
        List<List<String>> arg11 = Arrays.asList(Arrays.asList("Journey", "the"), Arrays.asList("is", "end"));
        List<List<String>> x1 = RemoveMatchingTuple.removeMatchingTuple(Arrays.asList(Arrays.asList("Part", "of"), Arrays.asList("the", "journey"), Arrays.asList("is ", "end")), Arrays.asList(Arrays.asList("Journey", "the"), Arrays.asList("is", "end")));
        List<List<String>> v1 = Arrays.asList(Arrays.asList("Part", "of"), Arrays.asList("the", "journey"), Arrays.asList("is ", "end"));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<String>> arg20 = Arrays.asList(Arrays.asList("Its", "been"), Arrays.asList("a", "long"), Arrays.asList("day", "without"));
        List<List<String>> arg21 = Arrays.asList(Arrays.asList("a", "long"), Arrays.asList("my", "friend"));
        List<List<String>> x2 = RemoveMatchingTuple.removeMatchingTuple(Arrays.asList(Arrays.asList("Its", "been"), Arrays.asList("a", "long"), Arrays.asList("day", "without")), Arrays.asList(Arrays.asList("a", "long"), Arrays.asList("my", "friend")));
        List<List<String>> v2 = Arrays.asList(Arrays.asList("Its", "been"), Arrays.asList("day", "without"));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
