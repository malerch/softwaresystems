package ss.week4;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MapUtil {
    /*@
      @ ensures \result ==> (\forall V value; map.values().contains(value);
      @ (\num_of K key; map.keySet().contains(key); map.get(key) == value) <= 1);
      @ ensures \result ==> !(\exists K k1, k2;
      @ map.keySet().contains(k1) && map.keySet().contains(k2) && !k1.equals(k2)
      @ && map.get(k1).equals(map.get(k2)));
      @*/
    public static <K, V> boolean isOneOnOne(Map<K, V> map) {
         for (K x1 : map.keySet()) {
             for (K x2 : map.keySet()) {
                 if (x1 != x2 && map.get(x1).equals(map.get(x2))) {
                     return false;
                 }
             }
         }
         return true;
    }

    public static <K, V> Map<V, Set<K>> inverse(Map<K, V> map) {

         return null;
    }

    public static <K, V, W> Map<K, W> compose(Map<K, V> f, Map<V, W> g) {
         // TODO: implement
         return null;
    }
}
