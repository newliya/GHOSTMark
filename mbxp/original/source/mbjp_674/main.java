import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveDuplicate {
public static String removeDuplicate(String string) {
if (string == null || string.length() == 0) {
return string;
}
HashSet<String> set = new HashSet<>();
String[] array;
array = string.split(" ");
String result;
result = "";
for (int position1 = 0; position1 < array.length; ++position1) {
if (!set.contains(array[position1])) {
set.add(array[position1]);
if (position1 == 0 || position1 == array.length - 1) {
result = array[position1];
} else {
result = result + " " + array[position1];
}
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
        String arg00 = "Python Exercises Practice Solution Exercises";
        String x0 = RemoveDuplicate.removeDuplicate("Python Exercises Practice Solution Exercises");
        String v0 = "Python Exercises Practice Solution";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Python Exercises Practice Solution Python";
        String x1 = RemoveDuplicate.removeDuplicate("Python Exercises Practice Solution Python");
        String v1 = "Python Exercises Practice Solution";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Python Exercises Practice Solution Practice";
        String x2 = RemoveDuplicate.removeDuplicate("Python Exercises Practice Solution Practice");
        String v2 = "Python Exercises Practice Solution";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
