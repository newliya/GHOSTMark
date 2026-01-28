import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaximumValue {
public static List<List<Object>> maximumValue(List<List<Object>> testList) {
List<List<Object>> maximumList = new ArrayList<>();
Map<String, Integer> recordMap = new HashMap<>();
for (List<Object> record : testList) {
String key;
key = (String) record.get(0);
List<Integer> tuple;
tuple = (List<Integer>) record.get(1);
int maxValue;
maxValue = 0;
for (int i = 0; i < tuple.size(); ++i) {
int record2;
record2 = tuple.get(i);
if (record2 > maxValue) {
maxValue = record2;
}
}
recordMap.put(key, maxValue);
}
for (Map.Entry<String, Integer> entry : recordMap.entrySet()) {
List<Object> record = new ArrayList<>();
record.add(entry.getKey());
record.add(entry.getValue());
maximumList.add(record);
}
return maximumList;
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
        List<List<Object>> arg00 = Arrays.asList(Arrays.asList("key1", Arrays.asList(3, 4, 5)), Arrays.asList("key2", Arrays.asList(1, 4, 2)), Arrays.asList("key3", Arrays.asList(9, 3)));
        List<List<Object>> x0 = MaximumValue.maximumValue(Arrays.asList(Arrays.asList("key1", Arrays.asList(3, 4, 5)), Arrays.asList("key2", Arrays.asList(1, 4, 2)), Arrays.asList("key3", Arrays.asList(9, 3))));
        List<List<Object>> v0 = Arrays.asList(Arrays.asList("key1", 5), Arrays.asList("key2", 4), Arrays.asList("key3", 9));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Object>> arg10 = Arrays.asList(Arrays.asList("key1", Arrays.asList(4, 5, 6)), Arrays.asList("key2", Arrays.asList(2, 5, 3)), Arrays.asList("key3", Arrays.asList(10, 4)));
        List<List<Object>> x1 = MaximumValue.maximumValue(Arrays.asList(Arrays.asList("key1", Arrays.asList(4, 5, 6)), Arrays.asList("key2", Arrays.asList(2, 5, 3)), Arrays.asList("key3", Arrays.asList(10, 4))));
        List<List<Object>> v1 = Arrays.asList(Arrays.asList("key1", 6), Arrays.asList("key2", 5), Arrays.asList("key3", 10));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Object>> arg20 = Arrays.asList(Arrays.asList("key1", Arrays.asList(5, 6, 7)), Arrays.asList("key2", Arrays.asList(3, 6, 4)), Arrays.asList("key3", Arrays.asList(11, 5)));
        List<List<Object>> x2 = MaximumValue.maximumValue(Arrays.asList(Arrays.asList("key1", Arrays.asList(5, 6, 7)), Arrays.asList("key2", Arrays.asList(3, 6, 4)), Arrays.asList("key3", Arrays.asList(11, 5))));
        List<List<Object>> v2 = Arrays.asList(Arrays.asList("key1", 7), Arrays.asList("key2", 6), Arrays.asList("key3", 11));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
