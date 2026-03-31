package WorkingWithCollections;

import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;

public class EnumMapDemo {
    static void main() {
        Map<DAY, String> map = new EnumMap<>(DAY.class);
        map.put(DAY.TUESDAY, "Exercise");
        map.put(DAY.WEDNESDAY, "Study");
        ConcurrentLinkedDeque<String>deque = new ConcurrentLinkedDeque<>();


        System.out.println(DAY.THURSDAY.ordinal());

    }
}
enum DAY  {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY,FRIDAY, SATURDAY, SUNDAY
}