import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ListifyList {
public static List<List<String>> listifyList(List<String> _list1) {
List<List<String>> _list = new ArrayList<>();
for (int _relation = 0; _relation < _list1.size(); ++_relation) {
List<String> _list2 = new ArrayList<>();
for (int _j = 0; _j < _list1.get(_relation).length(); ++_j) {
_list2.add(_list1.get(_relation).substring(_j, _j + 1));
}
_list.add(_list2);
}
return _list;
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
        List<String> arg00 = Arrays.asList("Red", "Blue", "Black", "White", "Pink");
        List<List<String>> x0 = ListifyList.listifyList(Arrays.asList("Red", "Blue", "Black", "White", "Pink"));
        List<List<String>> v0 = Arrays.asList(Arrays.asList("R", "e", "d"), Arrays.asList("B", "l", "u", "e"), Arrays.asList("B", "l", "a", "c", "k"), Arrays.asList("W", "h", "i", "t", "e"), Arrays.asList("P", "i", "n", "k"));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("python");
        List<List<String>> x1 = ListifyList.listifyList(Arrays.asList("python"));
        List<List<String>> v1 = Arrays.asList(Arrays.asList("p", "y", "t", "h", "o", "n"));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList(" red ", "green", " black", "blue ", " orange", "brown");
        List<List<String>> x2 = ListifyList.listifyList(Arrays.asList(" red ", "green", " black", "blue ", " orange", "brown"));
        List<List<String>> v2 = Arrays.asList(Arrays.asList(" ", "r", "e", "d", " "), Arrays.asList("g", "r", "e", "e", "n"), Arrays.asList(" ", "b", "l", "a", "c", "k"), Arrays.asList("b", "l", "u", "e", " "), Arrays.asList(" ", "o", "r", "a", "n", "g", "e"), Arrays.asList("b", "r", "o", "w", "n"));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
