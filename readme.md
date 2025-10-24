# Expanse

---
<p align="center">
  <a href="https://www.java.com/">
    <img src="https://img.shields.io/badge/Java-21+-blue" alt="Java"/>
  </a>
  <a href="license">
    <img src="https://img.shields.io/badge/License-MIT-yellow.svg" alt="License"/>
  </a>
  <a href="https://discord.com/invite/3K9yrZQRmS">
    <img src="https://img.shields.io/discord/1350369915521204276?label=Discord&color=7289DA&logo=discord&logoColor=white" alt="Discord"/>
  </a>
</p>

**Expanse** is a lightweight and extensible library for dynamic placeholder resolution in Java.  
It allows you to define type-safe placeholder registries and combine them into flexible groups that resolve text efficiently — all without using regular expressions.

---

<br>
<p align="center">
  <a href="https://discord.com/invite/3K9yrZQRmS">
    <img src="https://imgur.com/DvyC4jL.png" width="600" alt="Expanse preview">
  </a>
  <br/>
  <i>If you need help, join the Discord server.</i>
</p>
<br>

## Overview

Expanse is designed to make placeholder systems simple, efficient, and framework-independent.  
It separates placeholder definitions by type, allowing developers to register context-specific placeholders (such as Player, Server, or Global) and resolve them all at once through an `ExpanseGroup`.

This makes it ideal for projects that need flexible and reusable text interpolation —  
for example, chat systems, configuration loaders, UI frameworks, or command processors.

---

## Key Features

### Type-Safe Placeholder Definitions
Each placeholder belongs to an `Expanse<T>`, which is bound to a specific Java type.  
This ensures type safety and clear context when resolving placeholders.

### Multi-Context Resolution
Combine multiple expanses into an `ExpanseGroup` to resolve placeholders from different types in a single pass:
```text
{player.name}
{server.motd}
{date}
```

### High Performance
Parsing is done using lightweight character scanning — no regex, no reflection, and no string splitting.
This results in minimal overhead even for large-scale text processing.

### Framework Agnostic
Expanse is a pure Java library. It works in any environment:
* Bukkit / Paper / Folia plugins
* Velocity / BungeeCord
* Standalone Java applications or services

### Example usages
```java

void main(String[] args) {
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
```

Output:
````
Bytephoria Network
--------------------------
Welcome Foryy
Health: 19.7
Ping: 46ms
Server: Bytephoria Server (125 players)
Date: 2025-10-23
````

# Developer Benefits
* **Minimal Boilerplate**: Build complete placeholder systems in just a few lines.
* **Reusable**: Easily integrates into existing frameworks or plugins.
* **Optimized**: Fast resolution through character-based parsing.

## License

This project is released under the [MIT License](LICENSE), allowing free use, modification, and distribution.