package edu.io;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class TextSource implements Iterable<String>{
    private final String txt;

    public TextSource(String text) {
        this.txt = text;
    }


    @Override
    public Iterator<String> iterator() {
        return new CharacterIterator(txt);
    }

    public Iterator<String> wordIterator() {
        return new WordIterator(txt);
    }

    public Iterator<String> characterIterator() {
        return new CharacterIterator(txt);
    }

    public Iterator<String> sentenceIterator() {
        return new SentenceIterator(txt);
    }

    public Iterator<String> NumberIterator() {
        return new SentenceIterator(txt);
    }




    public static class CharacterIterator implements Iterator<String> {

        private final String txt;
        private int index = 0;

        public CharacterIterator(String txt) {
            this.txt = txt;
        }

        @Override
        public boolean hasNext() {
            return index < txt.length();
        }

        @Override
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return String.valueOf(txt.charAt(index++));
        }



    }



    public static class WordIterator implements Iterator<String> {

        private final String[] txt;
        private int index = 0;

        public WordIterator(String txt) {
            if (txt == null || txt.isEmpty()) {
                this.txt = new String[0];
            }
            else {
                this.txt = txt.trim().split("\\s+");
            }
        }


        @Override
        public boolean hasNext() {
            return index < txt.length;
        }

        @Override
        public String next() {
            if (!hasNext()) { throw new NoSuchElementException();}
            return txt[index++];
        }
    }



    public static class SentenceIterator implements Iterator<String> {

        private final String[] txt;
        private int index = 0;

        public SentenceIterator(String txt) {
            if (txt == null || txt.isEmpty()) {
                this.txt = new  String[0];
            }
            else {
                String txtt = txt.trim();
                if  (txtt.matches(".*[.?!].*")) {
                    this.txt = txtt.split("(?<=[.?!])\\s+");
                }
                else  {
                    this.txt = new String[]{txtt};
                }
            }
        }

        @Override
        public boolean hasNext() {
            return index < txt.length;
        }

        @Override
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return txt[index++];
        }



    }



}
