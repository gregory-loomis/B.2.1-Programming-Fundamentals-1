import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.InputStream;

public class MainTest {
    
    private final PrintStream originalOut = System.out;
    private final InputStream originalIn = System.in;
    private ByteArrayOutputStream outputStream;
    
    @BeforeEach
    public void setUp() {
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }
    
    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }
    
    private void provideInput(String data) {
        ByteArrayInputStream inputStream = new ByteArrayInputStream(data.getBytes());
        System.setIn(inputStream);
    }
    
    private String getOutput() {
        return outputStream.toString();
    }
    
    // Tests for p299_1
    @Test
    public void testP299_1_OutputsJoke() {
        Main.p299_1();
        String output = getOutput();
        assertFalse(output.isEmpty(), "Should output a joke");
        assertTrue(output.length() > 10, "Joke should have substantial content");
    }
    
    // Tests for p299_2
    @Test
    public void testP299_2_WithValidName() {
        provideInput("John\n");
        Main.p299_2();
        String output = getOutput();
        assertTrue(output.toLowerCase().contains("john"), "Output should contain the name");
        assertTrue(output.toLowerCase().contains("welcome") || output.toLowerCase().contains("hello") || output.toLowerCase().contains("hi"), 
                   "Output should contain a welcome message");
    }
    
    @Test
    public void testP299_2_WithNameContainingSpaces() {
        provideInput("Mary Smith\n");
        Main.p299_2();
        String output = getOutput();
        assertTrue(output.toLowerCase().contains("mary smith"), "Output should contain the full name");
    }
    
    // Tests for p299_3
    @Test
    public void testP299_3_DisplaysExpressions() {
        Main.p299_3();
        String output = getOutput();
        assertFalse(output.isEmpty(), "Should display expression results");
        assertTrue(output.contains("E") || output.toLowerCase().contains("result"), 
                   "Output should show values of E or results");
    }
    
    // Tests for p304_1
    @Test
    public void testP304_1_CalculatesAverageOfThreeNumbers() {
        provideInput("10\n20\n30\n");
        Main.p304_1();
        String output = getOutput();
        assertTrue(output.contains("20") || output.contains("20.0"), 
                   "Should display average of 20");
    }
    
    @Test
    public void testP304_1_WithDecimalNumbers() {
        provideInput("5.5\n10.5\n15.0\n");
        Main.p304_1();
        String output = getOutput();
        assertTrue(output.contains("10.3") || output.contains("10"), 
                   "Should display average");
    }
    
    @Test
    public void testP304_1_WithNegativeNumbers() {
        provideInput("-10\n10\n20\n");
        Main.p304_1();
        String output = getOutput();
        assertTrue(output.contains("6.6") || output.contains("6") || output.contains("7"), 
                   "Should handle negative numbers in average calculation");
    }
    
    // Tests for p304_2
    @Test
    public void testP304_2_DisplaysNameAndFutureAge() {
        provideInput("Alice\n25\n");
        Main.p304_2();
        String output = getOutput();
        assertTrue(output.toLowerCase().contains("alice"), "Output should contain the name");
        assertTrue(output.contains("35"), "Output should show age in 10 years (35)");
    }
    
    @Test
    public void testP304_2_WithYoungAge() {
        provideInput("Bob\n5\n");
        Main.p304_2();
        String output = getOutput();
        assertTrue(output.toLowerCase().contains("bob"), "Output should contain the name");
        assertTrue(output.contains("15"), "Output should show age in 10 years (15)");
    }
    
    // Tests for p304_3
    @Test
    public void testP304_3_SumsDigitsOfThreeDigitNumber() {
        provideInput("123\n");
        Main.p304_3();
        String output = getOutput();
        assertTrue(output.contains("6"), "Sum of 1+2+3 should be 6");
    }
    
    @Test
    public void testP304_3_WithZeros() {
        provideInput("100\n");
        Main.p304_3();
        String output = getOutput();
        assertTrue(output.contains("1"), "Sum of 1+0+0 should be 1");
    }
    
    @Test
    public void testP304_3_WithLargeDigits() {
        provideInput("999\n");
        Main.p304_3();
        String output = getOutput();
        assertTrue(output.contains("27"), "Sum of 9+9+9 should be 27");
    }
    
    // Tests for p310_1
    @Test
    public void testP310_1_DisplaysInfoOnThreeLines() {
        provideInput("John Doe\n123 Main St\n");
        Main.p310_1();
        String output = getOutput();
        assertTrue(output.toLowerCase().contains("john doe"), "Output should contain the name");
        assertTrue(output.contains("123 Main St"), "Output should contain the address");
        
        // Count newlines to verify 3 lines
        String[] lines = output.split("\n");
        assertTrue(lines.length >= 3, "Output should contain at least 3 lines");
    }
    
    @Test
    public void testP310_1_UsesNewlineCharacter() {
        provideInput("Jane Smith\n456 Oak Ave\n");
        Main.p310_1();
        String output = getOutput();
        
        // Verify newline characters are being used
        assertTrue(output.contains("\n"), "Should use \\n for line breaks");
    }
    
    // Tests for p310_2
    @Test
    public void testP310_2_ConcatenatesNamesAndShowsLength() {
        provideInput("John\nDoe\n");
        Main.p310_2();
        String output = getOutput();
        assertTrue(output.contains("John Doe"), "Output should contain full name with space");
        assertTrue(output.contains("7"), "Length without space should be 7");
    }
    
    @Test
    public void testP310_2_WithLongNames() {
        provideInput("Alexander\nHamilton\n");
        Main.p310_2();
        String output = getOutput();
        assertTrue(output.contains("Alexander Hamilton"), "Output should contain full name");
        assertTrue(output.contains("17"), "Length without space should be 17");
    }
    
    @Test
    public void testP310_2_WithShortNames() {
        provideInput("Al\nBo\n");
        Main.p310_2();
        String output = getOutput();
        assertTrue(output.contains("Al Bo"), "Output should contain full name");
        assertTrue(output.contains("4"), "Length without space should be 4");
    }
    
    // Tests for p310_3
    @Test
    public void testP310_3_ReplacesLetterWithAtSymbol() {
        provideInput("hello\ne\n");
        Main.p310_3();
        String output = getOutput();
        assertTrue(output.contains("h@llo"), "Should replace 'e' with '@'");
    }
    
    @Test
    public void testP310_3_WithMultipleOccurrences() {
        provideInput("banana\na\n");
        Main.p310_3();
        String output = getOutput();
        assertTrue(output.contains("b@n@n@"), "Should replace all 'a' with '@'");
    }
    
    @Test
    public void testP310_3_WithNoOccurrences() {
        provideInput("hello\nz\n");
        Main.p310_3();
        String output = getOutput();
        assertTrue(output.contains("hello"), "Should remain unchanged when letter not found");
    }
    
    @Test
    public void testP310_3_CaseSensitive() {
        provideInput("Hello\nH\n");
        Main.p310_3();
        String output = getOutput();
        assertTrue(output.contains("@ello"), "Should replace 'H' with '@'");
    }
}