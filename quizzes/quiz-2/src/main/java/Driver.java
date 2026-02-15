import java.util.Arrays;
import java.util.List;

public class Driver {
    public static void main(String[] args) throws CloneNotSupportedException {
        // Part 2
        System.out.println("-- PART 2 (Shallow Copy) --");
        BookShallowCopy bsc = new BookShallowCopy("The Old Man And The Sea", "Ernest Hemingway",
                Arrays.asList("Day One", "Day Two", "Day Three", "Day Four",
                        "Day Five"));
        BookShallowCopy bscClone = bsc.clone();
        bsc.setChapters(Arrays.asList("Uno", "Dos", "Tres", "Cuatro", "Cinco"));
        System.out.println("Original: \n" + bsc);
        System.out.println("Clone: \n" + bscClone);

        // Part 3
        System.out.println("-- PART 3 (Deep Copy) --");
        BookDeepCopy bdc = new BookDeepCopy("The Andromeda Strain", "Michael Crichton", Arrays.asList("Day One", "Day Two", "Day Three", "Day Four",
                "Day Five"));
        BookDeepCopy bdcClone = bdc.clone();
        bdc.setChapters(Arrays.asList("Un", "Deux", "Trois", "Quatre", "Cinq"));
        System.out.println("Original: \n" + bdc);
        System.out.println("Clone: \n" + bdcClone);
    }
}
