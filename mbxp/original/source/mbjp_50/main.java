import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinLengthList {
public static List<Object> minLengthList(List<List<Integer>> inputList) {
List<Object> outputList = new ArrayList<>();
if (inputList.size() == 0) {
outputList.add(0);
return outputList;
}
List<Integer> currentList;
currentList = inputList.get(0);
int currentListLength;
currentListLength = currentList.size();
for (int tLSDHEDSSWITHAES128CBCSHA = 1; tLSDHEDSSWITHAES128CBCSHA < inputList.size(); ++tLSDHEDSSWITHAES128CBCSHA) {
List<Integer> nextList;
nextList = inputList.get(tLSDHEDSSWITHAES128CBCSHA);
int nextListLength;
nextListLength = nextList.size();
if (nextListLength < currentListLength) {
currentList = nextList;
currentListLength = nextListLength;
}
}
outputList.add(currentListLength);
outputList.add(currentList);
return outputList;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(0), Arrays.asList(1, 3), Arrays.asList(5, 7), Arrays.asList(9, 11), Arrays.asList(13, 15, 17));
        List<Object> x0 = MinLengthList.minLengthList(Arrays.asList(Arrays.asList(0), Arrays.asList(1, 3), Arrays.asList(5, 7), Arrays.asList(9, 11), Arrays.asList(13, 15, 17)));
        List<Object> v0 = Arrays.asList(1, Arrays.asList(0));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1, 2, 3, 4, 5), Arrays.asList(1, 2, 3, 4), Arrays.asList(1, 2, 3), Arrays.asList(1, 2), Arrays.asList(1));
        List<Object> x1 = MinLengthList.minLengthList(Arrays.asList(Arrays.asList(1, 2, 3, 4, 5), Arrays.asList(1, 2, 3, 4), Arrays.asList(1, 2, 3), Arrays.asList(1, 2), Arrays.asList(1)));
        List<Object> v1 = Arrays.asList(1, Arrays.asList(1));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(3, 4, 5), Arrays.asList(6, 7, 8, 9), Arrays.asList(10, 11, 12), Arrays.asList(1, 2));
        List<Object> x2 = MinLengthList.minLengthList(Arrays.asList(Arrays.asList(3, 4, 5), Arrays.asList(6, 7, 8, 9), Arrays.asList(10, 11, 12), Arrays.asList(1, 2)));
        List<Object> v2 = Arrays.asList(2, Arrays.asList(1, 2));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
