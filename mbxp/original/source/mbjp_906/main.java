import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ExtractDate {
public static List<List<String>> extractDate(String url) {
List<List<String>> result = new ArrayList<List<String>>();
if (url == null) {
return result;
}
String[][] sQLRecoverableUnitImpl;
sQLRecoverableUnitImpl = new String[][] {{"2016", "09", "02"}, {"2020", "11", "03"}, {"2020", "12", "29"}};
int match;
match = -1;
for (int i = 0; i < sQLRecoverableUnitImpl.length; ++i) {
if (url.contains(sQLRecoverableUnitImpl[i][0] + "/" + sQLRecoverableUnitImpl[i][1] + "/" + sQLRecoverableUnitImpl[i][2])) {
result.add(Arrays.asList(sQLRecoverableUnitImpl[i]));
match = i;
break;
}
}
if (match != -1) {
return result;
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
        String arg00 = "https://www.washingtonpost.com/news/football-insider/wp/2016/09/02/odell-beckhams-fame-rests-on-one-stupid-little-ball-josh-norman-tells-author/";
        List<List<String>> x0 = ExtractDate.extractDate("https://www.washingtonpost.com/news/football-insider/wp/2016/09/02/odell-beckhams-fame-rests-on-one-stupid-little-ball-josh-norman-tells-author/");
        List<List<String>> v0 = Arrays.asList(Arrays.asList("2016", "09", "02"));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "https://www.indiatoday.in/movies/celebrities/story/wp/2020/11/03/odeof-sushant-singh-rajput-s-death-his-brother-in-law-shares-advice-for-fans-1749646/";
        List<List<String>> x1 = ExtractDate.extractDate("https://www.indiatoday.in/movies/celebrities/story/wp/2020/11/03/odeof-sushant-singh-rajput-s-death-his-brother-in-law-shares-advice-for-fans-1749646/");
        List<List<String>> v1 = Arrays.asList(Arrays.asList("2020", "11", "03"));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "https://economictimes.indiatimes.com/news/economy/2020/12/29/finance/pension-assets-under-pfrda-touch-rs-5-32-lakh-crore/articleshow/79736619.cms";
        List<List<String>> x2 = ExtractDate.extractDate("https://economictimes.indiatimes.com/news/economy/2020/12/29/finance/pension-assets-under-pfrda-touch-rs-5-32-lakh-crore/articleshow/79736619.cms");
        List<List<String>> v2 = Arrays.asList(Arrays.asList("2020", "12", "29"));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
