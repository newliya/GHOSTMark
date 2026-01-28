import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxAggregate {
public static List<Object> maxAggregate(List<List<Object>> _stdata) {
HashMap<String, Integer> _map = new HashMap<String, Integer>();
for (List<Object> _std : _stdata) {
String _name;
_name = (String) _std.get(0);
int _salary;
_salary = (int) _std.get(1);
if (_map.containsKey(_name)) {
int _temp;
_temp = _map.get(_name);
_map.put(_name, _salary + _temp);
} else {
_map.put(_name, _salary);
}
}
List<Object> _result = new ArrayList<Object>();
String _max_key;
_max_key = null;
int _pt2d;
_pt2d = 0;
for (String _key : _map.keySet()) {
if (_map.get(_key) > _pt2d) {
_max_key = _key;
_pt2d = _map.get(_key);
}
}
_result.add(_max_key);
_result.add(_pt2d);
return _result;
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
        List<List<Object>> arg00 = Arrays.asList(Arrays.asList("Juan Whelan", 90), Arrays.asList("Sabah Colley", 88), Arrays.asList("Peter Nichols", 7), Arrays.asList("Juan Whelan", 122), Arrays.asList("Sabah Colley", 84));
        List<Object> x0 = MaxAggregate.maxAggregate(Arrays.asList(Arrays.asList("Juan Whelan", 90), Arrays.asList("Sabah Colley", 88), Arrays.asList("Peter Nichols", 7), Arrays.asList("Juan Whelan", 122), Arrays.asList("Sabah Colley", 84)));
        List<Object> v0 = Arrays.asList("Juan Whelan", 212);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Object>> arg10 = Arrays.asList(Arrays.asList("Juan Whelan", 50), Arrays.asList("Sabah Colley", 48), Arrays.asList("Peter Nichols", 37), Arrays.asList("Juan Whelan", 22), Arrays.asList("Sabah Colley", 14));
        List<Object> x1 = MaxAggregate.maxAggregate(Arrays.asList(Arrays.asList("Juan Whelan", 50), Arrays.asList("Sabah Colley", 48), Arrays.asList("Peter Nichols", 37), Arrays.asList("Juan Whelan", 22), Arrays.asList("Sabah Colley", 14)));
        List<Object> v1 = Arrays.asList("Juan Whelan", 72);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Object>> arg20 = Arrays.asList(Arrays.asList("Juan Whelan", 10), Arrays.asList("Sabah Colley", 20), Arrays.asList("Peter Nichols", 30), Arrays.asList("Juan Whelan", 40), Arrays.asList("Sabah Colley", 50));
        List<Object> x2 = MaxAggregate.maxAggregate(Arrays.asList(Arrays.asList("Juan Whelan", 10), Arrays.asList("Sabah Colley", 20), Arrays.asList("Peter Nichols", 30), Arrays.asList("Juan Whelan", 40), Arrays.asList("Sabah Colley", 50)));
        List<Object> v2 = Arrays.asList("Sabah Colley", 70);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
