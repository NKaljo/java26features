package dev.nkaljo;

import java.util.List;
import java.util.Map;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Main {

    // lazy constants that defers init until first use
    private static final LazyConstant<String> CONFIG = LazyConstant.of(() -> {
        System.out.println("Initializing lazy constant CONIFG...");
        return "lazytest";
    });

    private static final List<String> JDK_VERSIONS = List.ofLazy(26, i -> {
        var version = i + 1;
        System.out.println("Loading jdk version" + version);
        return "JDK" + version;
    });

    // lazy map, values initialized on first access per key
    private static final Map<String, String> ENV = Map.ofLazy(
            Set.of("DB", "API_KEY", "PASSWORD"),
            key -> {
                System.out.println("Loading for key=" + key);
                return switch (key) {
                    case "DB" -> "mongodb";
                    case "API_KEY" -> "fdslkjfklds rnewj";
                    case "PASSWORD" -> "encrptedpass";
                    default -> "default";
                };
            }
    );

    static void main() {
        lazyConstantExample();
        lazyListExample();
        lazyMapExample();
    }

    private static void lazyConstantExample() {
        // Lazy constant
        System.out.println("Config has not been accessed yet");

        var config = CONFIG.get();
        System.out.println("Config has been accessed, init happened");
        System.out.println("Value: " + config);
    }

    private static void lazyListExample() {
        // Lazy list
        System.out.println("\n\nList has not been accessed yet");
        System.out.println("List has " + JDK_VERSIONS.size() + " but they're not initialized yet");

        var first = JDK_VERSIONS.getFirst();
        System.out.println("First element accessed " + first);
        var second = JDK_VERSIONS.get(1);
        System.out.println("Second element accessed " + second);

        first = JDK_VERSIONS.getFirst();
        System.out.println("First element cached " + first);
    }

    private static void lazyMapExample() {
        // Lazy map
        System.out.println("\n\nMap has " + ENV.size() + " entries, but none are initialized");
        System.out.println("Access entry for key DB" + ENV.get("DB"));
        System.out.println("Access entry for key API_KEY" + ENV.get("API_KEY"));
        System.out.println("Access entry for key PASSWORD" + ENV.get("PASSWORD"));

        ENV.forEach((k, v) -> System.out.println(k + "=" + v));
        System.out.println("All entries are initialized so there is no loading log ");
    }
}