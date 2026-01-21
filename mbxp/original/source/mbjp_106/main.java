import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AddLists {
public static List<Integer> addLists(List<Integer> testList, List<Integer> testTup) {
if (testList.size() != testTup.size()) {
System.out.println("Number of lists does not match the number of elements of the lists.");
System.exit(0);
}
List<Integer> newList = new ArrayList<>();
{
int aLL119;
aLL119 = 0;
while (aLL119 < testList.size()) {
newList.add(testList.get(aLL119));
++aLL119;
}
}
if (testList.size() == testTup.size()) {
newList.addAll(testList);
} else {
List<Integer> tempList = new ArrayList<>();
{
int aLL119;
aLL119 = 0;
while (aLL119 < testTup.size()) {
tempList.add(testTup.get(aLL119));
++aLL119;
}
}
newList.addAll(tempList);
}
return newList;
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
        List<Integer> arg00 = Arrays.asList(5, 6, 7);
        List<Integer> arg01 = Arrays.asList(9, 10);
        List<Integer> x0 = AddLists.addLists(Arrays.asList(5, 6, 7), Arrays.asList(9, 10));
        List<Integer> v0 = Arrays.asList(9, 10, 5, 6, 7);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(6, 7, 8);
        List<Integer> arg11 = Arrays.asList(10, 11);
        List<Integer> x1 = AddLists.addLists(Arrays.asList(6, 7, 8), Arrays.asList(10, 11));
        List<Integer> v1 = Arrays.asList(10, 11, 6, 7, 8);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(7, 8, 9);
        List<Integer> arg21 = Arrays.asList(11, 12);
        List<Integer> x2 = AddLists.addLists(Arrays.asList(7, 8, 9), Arrays.asList(11, 12));
        List<Integer> v2 = Arrays.asList(11, 12, 7, 8, 9);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
