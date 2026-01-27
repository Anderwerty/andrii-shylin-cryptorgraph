package ua.cryptograph.service;

public class Encoder {
    private final String alphabet;

    public Encoder(String alphabet) {
        this.alphabet = alphabet;
    }

    public String encode(String text, int key) {
        // key <= SYMBOLS.length, what if not *
        // c, 3
        // abcd
        // a -> d, b -> a, c -> d, d ->c
        char[] symbols = text.toCharArray();

        char[] encodedSymbol = new char[symbols.length];

        for (int i = 0; i < symbols.length; i++) {
            encodedSymbol[i] = encodeSymbol(symbols[i], key);
        }

        return new String(encodedSymbol);
    }

    private char encodeSymbol(char symbol, int key) {
        throw new UnsupportedOperationException();
    }

    private int getCharIndex(char symbol) {
        return alphabet.indexOf(symbol);
    }

    // DRY
    public String decode(String text, int key) {
        throw new UnsupportedOperationException();
    }
}
