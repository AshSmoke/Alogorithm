import com.sun.org.apache.bcel.internal.generic.NEW;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class FrequencyTracker {
    private final HashMap<Integer,Integer> cnt=new HashMap<>();
    private final HashMap<Integer,Integer> freq=new HashMap<>();

    public FrequencyTracker() {
    }

    public void update(int number,int delta){
        int c=cnt.merge(number,delta,Integer::sum);
        freq.merge(c-delta,-1,Integer::sum);
        freq.merge(c,1,Integer::sum);
    }

    public void add(int number) {
        update(number,1);
    }

    public void deleteOne(int number) {
        if(cnt.getOrDefault(number,0)>0){
            update(number,-1);
        }
    }

    public boolean hasFrequency(int frequency) {
        return freq.getOrDefault(frequency,0)>0;
    }
}
