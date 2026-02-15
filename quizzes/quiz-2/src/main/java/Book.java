import java.util.ArrayList;
import java.util.List;

public abstract class Book implements Cloneable {
    private String title;
    private String author;
    private ArrayList<String> chapters;

    public Book(String title, String author, ArrayList<String> chapters) {
        this.title = title;
        this.author = author;
        this.chapters = chapters;
    }

    public String getTitle() {
        return this.title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return this.author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }

    public ArrayList<String> getChapters() {
        return this.chapters;
    }
    public void setChapters(ArrayList<String> chapters) {
        this.chapters = chapters;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Title: ").append(this.getTitle()).append("\n");
        sb.append("Author: ").append(this.getAuthor()).append("\n");
        sb.append("Chapters: \n");
        for (String chapter: this.getChapters()) {
            sb.append(chapter).append("\n");
        }
        return sb.toString();
    }

    @Override
    public abstract Object clone() throws CloneNotSupportedException;
}
