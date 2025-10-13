package lambda_expression;

import java.util.Set;
import java.util.stream.Collectors;

public class User_2 {

    public static void main(String[] args) {
        String s = "gfsdgfskjhdbkuhjdbfsujyfdsjf362473547257354".toLowerCase();

        Set<Character> res = s.chars()
                              .mapToObj(i -> (char) i)
                              .filter(ch -> ch >= 'a' && ch <= 'z')
                              .collect(Collectors.toSet());

        System.out.println("Unique letters: " + res);
        System.out.println("Count: " + res.size());
    }
}