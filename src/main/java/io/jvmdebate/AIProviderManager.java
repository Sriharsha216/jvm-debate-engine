package io.jvmdebate;

public class AIProviderManager {

    public enum Mode {
        LIVE,
        SIMULATION
    }

    public record ProviderStatus(
        boolean geminiConfigured,
        boolean openRouterConfigured,
        boolean liveConfigurationAvailable,
        String activeMode
    ) {}

    private static boolean isConfigured(String name) {

        String value = System.getenv(name);

        return value != null && !value.isBlank();
    }

    public static ProviderStatus getStatus() {

        boolean gemini =
            isConfigured("GEMINI_API_KEY");

        boolean openRouter =
            isConfigured("OPENROUTER_API_KEY");

        return new ProviderStatus(
            gemini,
            openRouter,
            gemini && openRouter,
            Mode.SIMULATION.name()
        );
    }

    public AIProvider getGenerator(Mode mode) {

        if (mode == Mode.LIVE) {

            return new GeminiClient();
        }

        return prompt ->
            "[SIMULATED GENERATOR] "
            + "Offline test response. "
            + "No external AI request was made.";
    }

    public AIProvider getReviewer(Mode mode) {

        if (mode == Mode.LIVE) {

            return new OpenRouterClient();
        }

        return prompt ->
            "[SIMULATED REVIEWER] "
            + "Offline review completed. "
            + "Factual accuracy has not been evaluated.";
    }

    public static void main(String[] args)
            throws Exception {

        ProviderStatus status = getStatus();

        System.out.println("==========================");
        System.out.println(" AI PROVIDER MANAGER");
        System.out.println("==========================");

        System.out.println(
            "Gemini configured: "
            + status.geminiConfigured()
        );

        System.out.println(
            "OpenRouter configured: "
            + status.openRouterConfigured()
        );

        System.out.println(
            "Live configuration available: "
            + status.liveConfigurationAvailable()
        );

        System.out.println(
            "Active mode: " + status.activeMode()
        );

        AIProviderManager manager =
            new AIProviderManager();

        AIProvider generator =
            manager.getGenerator(Mode.SIMULATION);

        AIProvider reviewer =
            manager.getReviewer(Mode.SIMULATION);

        System.out.println(
            generator.generate("Test question")
        );

        System.out.println(
            reviewer.generate("Test answer")
        );
    }
}