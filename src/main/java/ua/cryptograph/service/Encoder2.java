package ua.cryptograph.service;

import ua.cryptograph.domain.Language;

import java.util.Map;

public class Encoder2 {
    private final Map<Language, String> languageToAlphabet;

    public Encoder2(Map<Language, String> languageToAlphabet) {
        this.languageToAlphabet = languageToAlphabet;
    }

    public String encode(Language language, String text, int key) {

        char[] symbols = text.toCharArray();

        char[] encodedSymbol = new char[symbols.length];

        for (int i = 0; i < symbols.length; i++) {
            encodedSymbol[i] = encodeSymbol(language, symbols[i], key);
        }

        return new String(encodedSymbol);
    }

    private char encodeSymbol(Language language, char symbol, int key) {
        throw new UnsupportedOperationException();
    }

    private int getCharIndex(Language language, char symbol) {
        String alphabet = languageToAlphabet.get(language);
        return alphabet == null ? -1 : alphabet.indexOf(symbol);
    }

    // DRY
    public String decode(Language language, String text, int key) {
        throw new UnsupportedOperationException();
    }
}
