package ss.week4;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MapUtil {
    /*@
      @ ensures \result ==> (\forall V value; map.values().contains(value);
      @ (\num_of K key; map.keySet().contains(key); map.get(key) == value) == 1);
      @ ensures \result ==> !(\exists K k1, k2;
      @ map.keySet().contains(k1) && map.keySet().contains(k2) && !k1.equals(k2)
      @ && map.get(k1).equals(map.get(k2)));
      @ pure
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

    /*@
      @ ensures (\forall V value; map.values().contains(value); \result.keySet().contains(value));
      @ ensures (\forall K key; map.keySet().contains(key);
      @ (\forall V value; map.values().contains(value) & map.get(key) == value;
      @ \result.get(value).contains(key)));
      @ ensures (\forall V value; \result.keySet().contains(value);
      @ ((\num_of K key; \result.get(value).contains(key); !map.get(key).equals(value)) == 0));
      @ pure
      @*/
    public static <K, V> Map<V, Set<K>> inverse(Map<K, V> map) {
        Map<V, Set<K>> inverse = new HashMap<V, Set<K>>();
        for (K key : map.keySet()) {
            V value = map.get(key);
            if (!inverse.containsKey(value)) {
                inverse.put(value, new HashSet<>());
            }
            inverse.get(value).add(key);
        }
        return inverse;
    }

    /*@
      @ requires (\forall V value; f.values().contains(value); g.keySet().contains(value));
      @ ensures (\forall K key; f.keySet().contains(key); \result.keySet().contains(key));
      @ ensures (\forall W value; g.values().contains(value); \result.values().contains(value));
      @ ensures (\forall K keyf; f.keySet().contains(keyf);
      @ (\forall V keyg; g.keySet().contains(keyg);
      @ f.get(keyf) == keyg ==> \result.get(keyf) == g.get(keyg)));
      @*/
    public static <K, V, W> Map<K, W> compose(Map<K, V> f, Map<V, W> g) {
        Map<K, W> composition = new HashMap<>();
        for (K keyf : f.keySet()) {
            for (V keyg : g.keySet()) {
                if (f.get(keyf) == keyg) {
                    composition.put(keyf, g.get(keyg));
                }
            }
        }
        return composition;
    }
}
