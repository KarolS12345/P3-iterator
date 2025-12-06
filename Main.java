package edu.io;

import javax.management.InvalidAttributeValueException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Usage: itx <type> <filename>");
            System.exit(1);
        }
        String type = args[0];
        String txt;
        if  (args.length > 1) {
            txt = Files.readString(Path.of(args[1]));
        }
        else {
            txt = new Scanner(System.in).nextLine();
        }

        var textSrc = new TextSource(txt);
        Iterator<String> mode;

        switch (type) {
            case "c" -> {
                System.out.println("Charcters");
                mode = textSrc.characterIterator();
                //while (c.hasNext()) { System.out.println(c.next()); }
            }
            case "w" -> {
                System.out.println("Words");
                mode = textSrc.wordIterator();
                //while (w.hasNext()) {System.out.println(w.next());}

            }
            case "s" -> {
                System.out.println("Sentences");
                mode = textSrc.sentenceIterator();
            }
            default -> {
                throw new IllegalArgumentException("use c or w or s");
            }

        }
        while (mode.hasNext()) {System.out.println(mode.next());}



    }
}