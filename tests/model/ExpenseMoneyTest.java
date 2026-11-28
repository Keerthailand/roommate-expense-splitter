package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for turning dollars into cents and back.
 */
public class ExpenseMoneyTest {

    @Test// 12.50 12.5 12 and $12.05 all turn into the right number of cents
    public void parsesNormalAmounts() {
        assertEquals(1250, Expense.parseDollars("12.50"));
        assertEquals(1250, Expense.parseDollars("12.5"));
        assertEquals(1200, Expense.parseDollars("12"));
        assertEquals(1205, Expense.parseDollars(" $12.05 "));
        assertEquals(-500, Expense.parseDollars("-5"));
    }


    @Test// text that isn't a real dollar amount, like abc 12.345 or 1.2.3 throws NumberFormatException
    public void rejectsBadAmounts() {
        assertThrows(NumberFormatException.class, () -> Expense.parseDollars(""));
        assertThrows(NumberFormatException.class, () -> Expense.parseDollars("abc"));
        assertThrows(NumberFormatException.class, () -> Expense.parseDollars("12.345"));
        assertThrows(NumberFormatException.class, () -> Expense.parseDollars("12."));
        assertThrows(NumberFormatException.class, () -> Expense.parseDollars("1.2.3"));
        assertThrows(NumberFormatException.class, () -> Expense.parseDollars("+5"));
    }

    @Test// cents print as dollars with two decimal places including small and negative amounts
    public void formatsCents() {
        assertEquals("$12.05", Expense.formatCents(1205));
        assertEquals("$0.07", Expense.formatCents(7));
        assertEquals("-$3.30", Expense.formatCents(-330));
    }

    @Test// parsing an amount and formatting it again gives back the same text
    public void parseAndFormatMatch() {
        assertEquals("$99.99", Expense.formatCents(Expense.parseDollars("99.99")));
    }
}