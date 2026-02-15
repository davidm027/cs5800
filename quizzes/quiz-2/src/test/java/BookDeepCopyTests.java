import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BookDeepCopyTests {
    @Test
    public void bookInstantiatesCorrectly() {
        String title = "The Andromeda Strain";
        String author = "Michael Crichton";
        List<String> chapters = Arrays.asList("Day One", "Day Two", "Day Three", "Day Four",
                "Day Five");

        BookDeepCopy bdc = new BookDeepCopy(title, author, chapters);
        assertAll("Should return book's metadata",
                () -> assertEquals(title, bdc.getTitle()),
                () -> assertEquals(author, bdc.getAuthor()),
                () -> assertEquals(chapters, bdc.getChapters()));
    }

    @Test
    public void deepCopyIsMade() throws CloneNotSupportedException {
        BookDeepCopy bdc = new BookDeepCopy("The Andromeda Strain", "Michael Crichton", Arrays.asList("Day One", "Day Two", "Day Three", "Day Four",
                "Day Five"));
        BookDeepCopy bdcClone = bdc.clone();
        bdc.setChapters(Arrays.asList("Un", "Deux", "Trois", "Quatre", "Cinq"));
        assertNotEquals(bdc.getChapters(), bdcClone.getChapters());
    }
}
