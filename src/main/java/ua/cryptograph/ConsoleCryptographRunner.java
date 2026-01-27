package ua.cryptograph;

import ua.cryptograph.service.CryptoService;
import ua.cryptograph.service.Encoder;

// command filePath key
public class ConsoleCryptographRunner {
    public static void main(String[] args) {
        Encoder encoder = new Encoder("abcd");
        CryptoService cryptoService = new CryptoService(encoder);

        cryptoService.service(args);
    }
}