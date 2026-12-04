import java.util.HashMap;

public class characterappearonce {
    public static void main(String[] args) {
        String str="JAVA";
        HashMap<Character,Integer> map=new HashMap<>();
        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (char ch : map.keySet()) {
            if (map.get(ch) == 1) {
                System.out.println(ch + " occurs " + map.get(ch) + " time");
            }
        }
    }
}
