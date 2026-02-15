import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BookShallowCopyTests {

    @Test
    public void bookInstantiatesCorrectly() {
        String title = "The Old Man And The Sea";
        String author = "Ernest Hemingway";
        List<String> chapters = Arrays.asList("Day One", "Day Two", "Day Three", "Day Four",
                "Day Five");

        BookShallowCopy bsc = new BookShallowCopy(title, author, chapters);
        assertAll("Should return book's metadata",
                () -> assertEquals(title, bsc.getTitle()),
                () -> assertEquals(author, bsc.getAuthor()),
                () -> assertEquals(chapters, bsc.getChapters()));
    }

    @Test
    public void shallowCopyIsMade() throws CloneNotSupportedException {
        BookShallowCopy bsc = new BookShallowCopy("The Old Man And The Sea", "Ernest Hemingway", Arrays.asList("Day One", "Day Two", "Day Three", "Day Four",
                "Day Five"));
        BookShallowCopy bscClone = bsc.clone();
        bsc.setChapters(Arrays.asList("Uno", "Dos", "Tres", "Cuatro", "Cinco"));
        assertEquals(bsc.getChapters(), bscClone.getChapters());
    }

}
