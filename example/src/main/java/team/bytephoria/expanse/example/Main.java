package team.bytephoria.expanse.example;

import team.bytephoria.expanse.Expanse;
import team.bytephoria.expanse.ExpanseGroup;
import team.bytephoria.expanse.example.context.ExampleGlobal;
import team.bytephoria.expanse.example.context.ExamplePlayer;
import team.bytephoria.expanse.example.context.ExampleServer;

/**
 * Example entry point demonstrating the basic usage of the Expanse API.
 * <p>
 * This class shows how to define type-specific expanses for different contexts
 * (player, server, and global), register them into a shared {@link ExpanseGroup},
 * and resolve placeholders from a single input string.
 */
public final class Main {

    public static void main(String[] args) {
        // Create an Expanse for players, defining player-specific placeholders.
        final Expanse<ExamplePlayer> playerExpanse = Expanse.of(ExamplePlayer.class)
                .register("name", ExamplePlayer::name)
                .register("health", examplePlayer -> String.format("%.1f ❤", examplePlayer.health()))
                .register("ping", examplePlayer -> examplePlayer.ping() + "ms")
                .build();

        // Create an Expanse for server data placeholders.
        final Expanse<ExampleServer> serverExpanse = Expanse.of(ExampleServer.class)
                .register("motd", ExampleServer::motd)
                .register("online", exampleServer -> exampleServer.onlinePlayers() + " players")
                .build();

        // Create a global Expanse for general-purpose placeholders.
        final Expanse<ExampleGlobal> globalExpanse = Expanse.of(ExampleGlobal.class)
                .register("date", ExampleGlobal::getDate)
                .register("brand", ExampleGlobal::getBrand)
                .build();

        // Combine all expanses into a single shared group.
        final ExpanseGroup expanseGroup = ExpanseGroup.create()
                .register("server", serverExpanse)
                .register(playerExpanse) // automatically uses "exampleplayer" as prefix (from class name)
                .registerGlobal(globalExpanse)
                .build();

        // Create example contexts for placeholder resolution.
        final ExamplePlayer player = new ExamplePlayer("Foryy", 19.7, 46);
        final ExampleServer server = new ExampleServer("Bytephoria Server", 125);
        final ExampleGlobal global = new ExampleGlobal();

        // Input text containing both prefixed and global placeholders.
        final String message = """
                {brand} Network
                --------------------------
                Welcome {exampleplayer.name}
                Health: {exampleplayer.health}
                Ping: {exampleplayer.ping}
                Server: {server.motd} ({server.online})
                Date: {date}
                """;

        // Resolve all placeholders in a single pass.
        final String resolved = expanseGroup.resolve(message, player, server, global);

        // Print the resolved output.
        System.out.println(resolved);
    }

}
