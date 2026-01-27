package ua.cryptograph.service;

import ua.cryptograph.domain.Command;

public class CryptoService {
    private final Encoder encoder;

    public CryptoService(Encoder encoder) {
        this.encoder = encoder;
    }

    public void service(String[] args) {
        System.out.println(args.length);

        for (String arg : args) {
            System.out.println(arg);
        }
        if (!(args.length == 2 || args.length == 3)) {
            throw new IllegalArgumentException("Your message...");
        }

        // transform string into enum
        Command command = Command.valueOf(args[0]);
        // command filePath key
        // 1) English, 2) filePath --> text
        switch (command) {
            case ENCRYPT:
                System.out.println(args[1] + " " + args[2] + " encrypt");
                String encodeText = encoder.encode(args[1], Integer.parseInt(args[2]));
                System.out.println(encodeText);
                break;
            case DECRYPT:
                System.out.println(args[1] + " " + args[2] + " decrypt");
                break;
            case BRUTE_FORCE:
                System.out.println(args[1] + " brute force");
                break;
        }
    }
}
