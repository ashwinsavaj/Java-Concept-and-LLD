package ashwin.lld.p03_strings;

import java.util.StringTokenizer;

/**
 * String tokenizer is used to chop to the string in order to produce smaller token
 *
 **/
public class P14_StringTokeniizer {

    public static void main(String[] args) {
        StringTokenizer tokenizer = new StringTokenizer("My name is ashwin savaj");

        while(tokenizer.hasMoreTokens()){
            System.out.println(tokenizer.nextToken());
        }
    }
}
