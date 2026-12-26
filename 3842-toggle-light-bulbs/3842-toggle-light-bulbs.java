import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> nBulbs = new ArrayList<>();

        for (int i = 0; i < bulbs.size(); i++) {
            Integer bulb = bulbs.get(i);
            if (nBulbs.contains(bulb)) {
                nBulbs.remove(bulb);
            } else {
                nBulbs.add(bulb);
            }
        }

        Collections.sort(nBulbs);
        return nBulbs;
    }
}