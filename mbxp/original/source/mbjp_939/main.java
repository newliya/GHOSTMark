import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SortedModels {
public static List<HashMap<String, Object>> sortedModels(List<HashMap<String, Object>> ChangedPropertyValue) {
Collections.sort(ChangedPropertyValue, (X, Y) -> {
int Model1;
Model1 = (int) Y.get("model");
int Model2;
Model2 = (int) X.get("model");
if (Model1 <= Model2) {
if (Model1 == Model2) {
return 0;
}
} else {
return 1;
}
return -1;
});
return ChangedPropertyValue;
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
        List<HashMap<String, Object>> arg00 = Arrays.asList(new HashMap(){{put("make", "Nokia");put("model", 216);put("color", "Black");}}, new HashMap(){{put("make", "Mi Max");put("model", 2);put("color", "Gold");}}, new HashMap(){{put("make", "Samsung");put("model", 7);put("color", "Blue");}});
        List<HashMap<String, Object>> x0 = SortedModels.sortedModels(Arrays.asList(new HashMap(){{put("make", "Nokia");put("model", 216);put("color", "Black");}}, new HashMap(){{put("make", "Mi Max");put("model", 2);put("color", "Gold");}}, new HashMap(){{put("make", "Samsung");put("model", 7);put("color", "Blue");}}));
        List<HashMap<String, Object>> v0 = Arrays.asList(new HashMap(){{put("make", "Nokia");put("model", 216);put("color", "Black");}}, new HashMap(){{put("make", "Samsung");put("model", 7);put("color", "Blue");}}, new HashMap(){{put("make", "Mi Max");put("model", 2);put("color", "Gold");}});
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<HashMap<String, Object>> arg10 = Arrays.asList(new HashMap(){{put("make", "Vivo");put("model", 20);put("color", "Blue");}}, new HashMap(){{put("make", "oppo");put("model", 17);put("color", "Gold");}}, new HashMap(){{put("make", "Apple");put("model", 11);put("color", "red");}});
        List<HashMap<String, Object>> x1 = SortedModels.sortedModels(Arrays.asList(new HashMap(){{put("make", "Vivo");put("model", 20);put("color", "Blue");}}, new HashMap(){{put("make", "oppo");put("model", 17);put("color", "Gold");}}, new HashMap(){{put("make", "Apple");put("model", 11);put("color", "red");}}));
        List<HashMap<String, Object>> v1 = Arrays.asList(new HashMap(){{put("make", "Vivo");put("model", 20);put("color", "Blue");}}, new HashMap(){{put("make", "oppo");put("model", 17);put("color", "Gold");}}, new HashMap(){{put("make", "Apple");put("model", 11);put("color", "red");}});
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<HashMap<String, Object>> arg20 = Arrays.asList(new HashMap(){{put("make", "micromax");put("model", 40);put("color", "grey");}}, new HashMap(){{put("make", "poco");put("model", 60);put("color", "blue");}});
        List<HashMap<String, Object>> x2 = SortedModels.sortedModels(Arrays.asList(new HashMap(){{put("make", "micromax");put("model", 40);put("color", "grey");}}, new HashMap(){{put("make", "poco");put("model", 60);put("color", "blue");}}));
        List<HashMap<String, Object>> v2 = Arrays.asList(new HashMap(){{put("make", "poco");put("model", 60);put("color", "blue");}}, new HashMap(){{put("make", "micromax");put("model", 40);put("color", "grey");}});
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
