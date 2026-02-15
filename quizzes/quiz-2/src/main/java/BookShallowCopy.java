import java.util.ArrayList;
import java.util.List;

public class BookShallowCopy extends Book {
    public BookShallowCopy(String title, String author, ArrayList<String> chapters) {
        super(title, author, chapters);
    }

    @Override
    public BookShallowCopy clone() throws CloneNotSupportedException {
        try {
            return new BookShallowCopy(this.getTitle(), this.getAuthor(),
                    this.getChapters());
        } catch (Exception e) {
            throw new CloneNotSupportedException();
        }
    }
}
