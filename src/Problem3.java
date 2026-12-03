import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Problem3 {

    public static final int MAX = 141;

    public static void main(String[] args) {
        System.out.println("Advent of Code 2026 - Day 3");
        List<String> lines = Common.readFile(Problem3.class.getName() + ".txt");
        String[] arr = lines.toArray(String[]::new);
        String[][] charMatrix = new String[MAX][MAX];
        for (int i = 0; i < arr.length; i++) {
            String line = arr[i];
            for (int i1 = 0; i1 < line.length(); i1++) {
                charMatrix[i][i1] = String.valueOf(line.charAt(i1));
            }
        }

        solvePart1(charMatrix);
        solvePart2(charMatrix);
    }

    private static void solvePart1(String[][] charMatrix) {
        int squareCount = 0;
        for (int i = 0; i < charMatrix.length; i++) {
            for (int i1 = 0; i1 < charMatrix[i].length; i1++) {
                if(isTree(charMatrix, i, i1)) {
                    for(int squareSize = 1; squareSize < MAX; squareSize++) {
                        if(isTree(charMatrix, i + squareSize, i1) && isTree(charMatrix, i, i1 + squareSize)
                            && isTree(charMatrix, i + squareSize, i1 + squareSize)) {
                            squareCount+=1;
                        }

                    }
                }
            }
        }
        System.out.println(squareCount);
    }

    private static void solvePart2(String[][] charMatrix) {
        int squareCount = 0;
        for (int i = 0; i < charMatrix.length; i++) {
            for (int i1 = 0; i1 < charMatrix[i].length; i1++) {
                if(isTree(charMatrix, i, i1)) {
                    for(int squareSize = 1; squareSize < MAX; squareSize++) {
                        if(isTree(charMatrix, i + squareSize, i1) && isTree(charMatrix, i, i1 + squareSize)
                                && isTree(charMatrix, i + squareSize, i1 + squareSize)) {
                            squareCount+=1;
                        }
                        for (int squareOffset = 1; squareOffset < MAX; squareOffset ++) {
                            if(isTree(charMatrix, i + squareSize, i1 - squareOffset) && isTree(charMatrix, i + squareOffset, i1 + squareSize)
                                    && isTree(charMatrix, i + squareSize + squareOffset, i1 + squareSize - squareOffset)) {
                                squareCount+=1;
                            }
                        }
                    }

                }
            }
        }
        System.out.println(squareCount);
    }

    private static boolean isTree(String[][] charMatrix, int i, int i1) {
        if(i >= MAX || i1 >= MAX || i < 0 || i1 < 0) {
            return false;
        }
        return Objects.equals(charMatrix[i][i1], "#");
    }
}
