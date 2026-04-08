package Lab9;
import java.util.*;
import java.util.function.*;

public class Stringprocessor {
    public void processStrings(List<String> list, Predicate<String> filter, 
                               Function<String, String> transformer, Consumer<String> action) {
        for (String s : list) {
            if (filter.test(s)) {
                String transformed = transformer.apply(s);
                action.accept(transformed);
            }
        }
    }
}