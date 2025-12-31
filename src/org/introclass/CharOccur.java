package org.introclass;

import java.util.LinkedHashMap;
import java.util.Map;

public class CharOccur {

    public static void main(String[] args) {

        String s = "Haappy birthday";
        Map<Character, Integer> mp = new LinkedHashMap<Character, Integer>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (mp.containsKey(ch)) {
                mp.put(ch, mp.get(ch) + 1);
            } else {
                mp.put(ch, 1);
            }
        }

        for (Map.Entry<Character, Integer> m : mp.entrySet()) {
            System.out.println(m.getKey() + " = " + m.getValue());
        }
    }
}
