package sudoku.view;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;
import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;

public class DifficultyBusinessRuleTest {

    /**
     * Business Rule: The system must clear a specific number of fields 
     * based on the chosen difficulty to ensure the intended challenge level.
     * Easy: 30 | Medium: 50 | Hard: 70
     */
    @ParameterizedTest
    @CsvSource({
        "EASY, 30",
        "MEDIUM, 50",
        "HARD, 70"
    })
    void testDifficultyClearsExactFieldCount(String difficultyName, int expectedClearedFields) {
        // Setup: Create a completely filled (solved) board
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        board.solveGame(); 

        // Execute: Apply the business rule from the View layer
        DifficultyEnum difficulty = DifficultyEnum.valueOf(difficultyName);
        difficulty.clearSudokuFieldsFromSudokuBoardBasedOnDifficulty(board);

        // Verify: Count empty fields to ensure the rule was applied correctly
        int actualClearedFields = 0;
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (board.getField(col, row).getValue() == 0) {
                    actualClearedFields++;
                }
            }
        }

        assertEquals(expectedClearedFields, actualClearedFields, 
            "Business Rule Violation: " + difficultyName + " difficulty did not clear the correct number of fields.");
    }
}
