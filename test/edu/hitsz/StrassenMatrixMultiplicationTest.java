import edu.hitsz.StrassenMatrixMultiplication;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StrassenMatrixMultiplicationTest {
    private final StrassenMatrixMultiplication strassen = new StrassenMatrixMultiplication();

    @Test
    void testAdd() {
        int[][] A = {{1, 2}, {3, 4}};
        int[][] B = {{5, 6}, {7, 8}};
        int[][] expected = {{6, 8}, {10, 12}};
        assertArrayEquals(expected, strassen.add(A, B));
    }

    @Test
    void testSub() {
        int[][] A = {{5, 6}, {7, 8}};
        int[][] B = {{1, 2}, {3, 4}};
        int[][] expected = {{4, 4}, {4, 4}};
        assertArrayEquals(expected, strassen.sub(A, B));
    }

    @Test
    void testSplit() {
        int[][] P = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}};
        int[][] C = new int[2][2];

        // Test splitting top-left quadrant
        strassen.split(P, C, 0, 0);
        assertArrayEquals(new int[][]{{1, 2}, {5, 6}}, C);

        // Test splitting top-right quadrant
        strassen.split(P, C, 0, 2);
        assertArrayEquals(new int[][]{{3, 4}, {7, 8}}, C);
    }

    @Test
    void testJoin() {
        int[][] P = new int[4][4];
        int[][] C = {{1, 2}, {3, 4}};

        // Test joining to top-left quadrant
        strassen.join(C, P, 0, 0);
        assertArrayEquals(new int[][]{{1, 2, 0, 0}, {3, 4, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, P);

        // Reset P
        P = new int[4][4];
        // Test joining to bottom-right quadrant
        strassen.join(C, P, 2, 2);
        assertArrayEquals(new int[][]{{0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 1, 2}, {0, 0, 3, 4}}, P);
    }

    @Test
    void testMultiplySmallMatrix() {
        int[][] A = {{1, 2}, {3, 4}};
        int[][] B = {{5, 6}, {7, 8}};
        int[][] expected = {{19, 22}, {43, 50}};
        assertArrayEquals(expected, strassen.multiply(A, B));
    }

    @Test
    void testMultiplyLargerMatrix() {
        int[][] A = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
        };
        int[][] B = {
                {16, 15, 14, 13},
                {12, 11, 10, 9},
                {8, 7, 6, 5},
                {4, 3, 2, 1}
        };
        int[][] expected = {
                {80, 70, 60, 50},
                {240, 214, 188, 162},
                {400, 358, 316, 274},
                {560, 502, 444, 386}
        };
        assertArrayEquals(expected, strassen.multiply(A, B));
    }

    @Test
    void testMultiplyIdentityMatrix() {
        int[][] A = {{1, 0, 0, 0}, {0, 1, 0, 0}, {0, 0, 1, 0}, {0, 0, 0, 1}};
        int[][] B = {{5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}, {17, 18, 19, 20}};
        assertArrayEquals(B, strassen.multiply(A, B));
    }
}