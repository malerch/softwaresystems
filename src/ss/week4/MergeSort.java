package ss.week4;

import java.util.ArrayList;
import java.util.List;

public class MergeSort {
    /*@
      @ requires data != null;
      @ ensures (\forall int i, j; 0 <= i & i < j & j < \result.size();
      @ (\result.get(i)).compareTo(\result.get(j)) < 0);
      @ ensures (\result.size() == data.size());
      @ ensures (\forall int i; 0 <= i & i < \result.size(); data.contains(\result.get(i)));
      @*/
    public static <E extends Comparable<E>> List<E> mergeSort(List<E> data) {
        if (data.size() <= 1) {
            return data;
        }
        List<E> fst = mergeSort(data.subList(0, data.size() / 2));
        List<E> snd = mergeSort(data.subList(data.size() / 2, data.size()));
        List<E> result = new ArrayList<>();
        int fi = 0;
        int si = 0;
        while (fi < fst.size() && si < snd.size()) {
            if (fst.get(fi).compareTo(snd.get(si)) < 0) {
                result.add(fst.get(fi));
                fi++;
            } else {
                result.add(snd.get(si));
                si++;
            }
        }
        if (fi < fst.size()) {
            result.addAll(fst.subList(fi, fst.size()));
        }
        if (si < snd.size()) {
            result.addAll(snd.subList(si, snd.size()));
        }
        return result;
    }
}
