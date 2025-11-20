package codeexamples;

import java.util.LinkedHashMap;
import java.util.Map;

public class NonRepeatedCharacterDemo {

    public static void main(String[] args) {

         char c = getFirstNonRepeatedChar("aabbcddeffg");
        System.out.println("Non Repeated Character = "+c);

    }

    private static char getFirstNonRepeatedChar(String str) {

        Map<Character, Integer> countMap = new LinkedHashMap<>(str.length());
        for (char ch : str.toCharArray()) {
            countMap.put(ch, countMap.containsKey(ch) ? countMap.getOrDefault(ch,1) + 1 : 1);
        }
        for (Map.Entry<Character, Integer> entry : countMap.entrySet()){
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        throw new RuntimeException("didn't find any non repeated character ");

    }
}
