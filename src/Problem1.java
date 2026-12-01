import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Problem1 {
    public static void main(String[] args) {
        System.out.println("Advent of Code 2026 - Day 1");
        List<String> lines = Common.readFile(Problem1.class.getName() + ".txt");
        printMostCommon(lines);
        printLeastCommon(lines);
    }

    private static void printMostCommon(List<String> lines) {
        Map<String, Integer> appearance = new HashMap<>();
        for (String line : lines) {
            if (appearance.containsKey(line)) {
                incrementApparition(appearance, line);
            }
            else {
                addNewItem(appearance, line);
            }
        }
        List<Map.Entry<String, Integer>> top3 = appearance.entrySet()
                .stream()
                .sorted((Map.Entry.<String, Integer>comparingByValue().reversed()))
                .limit(3)
                .collect(Collectors.toList());
        Long result = 1L;
        for (Map.Entry<String, Integer> stringIntegerEntry : top3) {
            result *= Long.parseLong(stringIntegerEntry.getKey());
        }
        System.out.println(result);
    }

    private static void printLeastCommon(List<String> lines) {
        Map<String, Integer> appearance = new HashMap<>();
        for (String line : lines) {
            if (appearance.containsKey(line)) {
                incrementApparition(appearance, line);
            }
            else {
                addNewItem(appearance, line);
            }
        }
        List<Map.Entry<String, Integer>> top3 = appearance.entrySet()
                .stream()
                .sorted((Map.Entry.comparingByValue()))
                .limit(3)
                .collect(Collectors.toList());
        Long result = 1L;
        for (Map.Entry<String, Integer> stringIntegerEntry : top3) {
            result *= Long.parseLong(stringIntegerEntry.getKey());
        }
        System.out.println(result);
    }

    private static void incrementApparition(Map<String, Integer> map, String line) {
        map.replace(line, map.get(line), map.get(line) + 1);
    }

    private static void addNewItem (Map<String, Integer> map, String key) {
        map.putIfAbsent(key, 1);
    }
}
