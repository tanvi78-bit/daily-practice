/*import java.util.*;
public class Frequencyushashmap {
public static void main(String[] args) {
        String str = "programming";

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } 
            else {
                map.put(ch, 1);
            }
        }

        System.out.println(map);
    }
}*/
/*import java.util.*;
public class Frequencyushashmap {
public static void main(String[] args) {
    String str="Java";
    HashMap<Character,Integer> map=new HashMap<>();
    for(char ch: str.toCharArray()){
        map.put(ch,map.getOrDefault(ch,0)+1);
    }
    System.out.println(map);

}}*/
/*import java.util.*;
public class Frequencyushashmap {
public static void main(String[] args) {
    String str="Java is a programming language java is dynamic";
    String[] words=str.split("");
    HashMap<String,Integer> map=new HashMap<>();
    for(String word:words){
        map.put(word,map.getOrDefault(word,0)+1);
    }
    System.out.println(map);
}}*/
import java.util.*;
public class Frequencyushashmap {
public static void main(String[] args) {
    int arr[]={1,2,2,3,3,3};
    HashMap<Integer,Integer> map=new HashMap<>();
   for(int num:arr){
    map.put(num,map.getOrDefault(num,0)+1);
   }
    System.out.println(map);
}
}
