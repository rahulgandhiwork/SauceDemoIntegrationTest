package utilities;

import java.util.List;

public class Util {
    public String listToString(List<String> list) {
        return String.join(", ", list);
    }

    public int getRandomNaturalNumber(int max) {
        return (int) Math.floor(Math.random() * max);
    }
}
