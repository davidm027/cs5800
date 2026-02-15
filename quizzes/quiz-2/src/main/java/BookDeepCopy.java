import java.util.*;

public class BookDeepCopy extends Book {
    public BookDeepCopy(String title, String author, ArrayList<String> chapters) {
        super(title, author, chapters);
    }

    @Override
    public BookDeepCopy clone() throws CloneNotSupportedException {
        try {
            ArrayList<String> clonedNums = (ArrayList<String>) this.getChapters().clone();
            return new BookDeepCopy(this.getTitle(), this.getAuthor(), clonedNums);
        } catch (Exception e) {
            throw new CloneNotSupportedException();
        }
    }
}
