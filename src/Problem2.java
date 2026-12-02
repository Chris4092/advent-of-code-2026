import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Problem2 {
    public static void main(String[] args) {
        System.out.println("Advent of Code 2026 - Day 2");
        List<String> lines = Common.readFile(Problem2.class.getName() + ".txt");
        String sequence = "roygbv".repeat(10000);
        String goal = lines.get(0);
        part1(goal, sequence);
        part2(goal, sequence);
    }

    private static void part1(String goal, String sequence) {
        solve(goal, sequence);
    }

    private static void solve(String goal, String sequence) {
        int sequenceIdx = 0;
        for (int i = 0; i < goal.length(); i++) {
            String subSequence = sequence.substring(sequenceIdx + 1);
            subSequence = subSequence.replaceFirst(String.valueOf(goal.charAt(i)), "p");
            int idx = subSequence.indexOf("p");
            sequenceIdx += idx + 1;
        }
        System.out.println(sequenceIdx);
    }

    private static void part2(String goal, String sequence) {
        goal = rearrangeSequence(goal);
        solve(goal, sequence);
    }

    private static String rearrangeSequence(String sequence) {
        Map<String, Integer> apparitions = new HashMap<>();
        for (int i = 0; i < sequence.length(); i++) {
            String key = String.valueOf(sequence.charAt(i));
            if(apparitions.containsKey(key)) {
                apparitions.compute(key, (k, value) -> value + 1);
            }
            else {
                apparitions.put(key,1);
            }
        }
        return "r".repeat(apparitions.getOrDefault("r",0))
                .concat("v".repeat(apparitions.getOrDefault("v",0)))
                .concat("b".repeat(apparitions.getOrDefault("b",0)))
                .concat("g".repeat(apparitions.getOrDefault("g",0)))
                .concat("y".repeat(apparitions.getOrDefault("y",0)))
                .concat("o".repeat(apparitions.getOrDefault("o",0)));

    }
}
