import java.util.HashMap;

public class Duplicatesusinghashmap1 {
    public static void main(String[] args) {
    int arr[] = {10, 20, 30, 20, 40, 10, 20, 50};
    HashMap<Integer, Integer> map = new HashMap<>();
        for (int num: arr) {
       map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for (int key: map.keySet()) {
         if (map.get(key) > 1) {
                System.out.println(key + " occurs " + map.get(key) + " times");
            }
        }
    }
}
