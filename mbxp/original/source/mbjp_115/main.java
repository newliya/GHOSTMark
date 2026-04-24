import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class EmptyDit {
public static Boolean emptyDit(Object _expired) {
Boolean _empty_dit;
_empty_dit = true;
if (_expired instanceof List) {
for (Object _obj : (List) _expired) {
if (!(_obj instanceof Map)) {
_empty_dit = false;
break;
}
}
}
return _empty_dit;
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
        Object arg00 = Arrays.asList(new HashMap(){{}}, new HashMap(){{}}, new HashMap(){{}});
        Boolean x0 = EmptyDit.emptyDit(Arrays.asList(new HashMap(){{}}, new HashMap(){{}}, new HashMap(){{}}));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        Object arg10 = Arrays.asList(new HashSet(){{add(1);add(2);}}, new HashMap(){{}}, new HashMap(){{}});
        Boolean x1 = EmptyDit.emptyDit(Arrays.asList(new HashSet(){{add(1);add(2);}}, new HashMap(){{}}, new HashMap(){{}}));
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        Object arg20 = new HashMap(){{}};
        Boolean x2 = EmptyDit.emptyDit(new HashMap(){{}});
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
