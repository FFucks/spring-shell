package com.ffucks.command;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile({"dev","test"})
@Component
@org.springframework.shell.command.Command // (Spring Shell 3)
public class InternalCommands {

    // Ex.: poderia injetar um service/repo aqui
    // private final MyService service;

    @org.springframework.shell.command.Command(command = "ping")
    public String ping() {
        return "pong";
    }

    @org.springframework.shell.command.Command(command = "seed")
    public String seed(
            @org.springframework.shell.command.Option(longNames = "count", shortNames = 'n', defaultValue = "10")
            int count
    ) {
        // service.seed(count);
        return "seeded " + count;
    }
}
