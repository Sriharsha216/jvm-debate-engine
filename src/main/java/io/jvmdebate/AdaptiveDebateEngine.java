package io.jvmdebate;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import com.google.gson.GsonBuilder;

public class AdaptiveDebateEngine {

    private final AdaptiveController controller =
        new AdaptiveController();

    private final AIProviderManager providerManager =
        new AIProviderManager();

    private final AIProvider generatorProvider =
        providerManager.getGenerator(
            AIProviderManager.Mode.SIMULATION
        );

    private final AIProvider reviewerProvider =
        providerManager.getReviewer(
            AIProviderManager.Mode.SIMULATION
        );

    public record RoundResult(
        int round,
        String mode,
        String generator,
        String reviewer,
        String revisedAnswer,
        double disagreement,
        double cpu,
        double heapPercent,
        String decision
    ) {}

    public record DebateResult(
        String question,
        String strategy,
        String mode,
        List<RoundResult> rounds,
        String finalAnswer,
        int totalRounds,
        int operations,
        int optimizedRounds,
        double latencyMs,
        double heapChangeMB,
        long gcEvents,
        long gcTimeMs,
        int realApiCalls
    ) {}

    private String generateAnswer(
            String question,
            int round) throws Exception {

        var fixture =
            BenchmarkDataset.findQuestion(question);

        if (fixture != null) {

            return round == 1
                ? fixture.generatorAnswer()
                : fixture.reviewerAnswer();
        }

        return generatorProvider.generate(question);
    }

    private String reviewAnswer(
            String question,
            String generator,
            int round) throws Exception {

        var fixture =
            BenchmarkDataset.findQuestion(question);

        if (fixture != null) {

            return fixture.reviewerAnswer();
        }

        return reviewerProvider.generate(
            "Question: " + question
            + "\nProposed answer: " + generator
            + "\nProvide an independent answer."
        );
    }

    public DebateResult execute(
            String question,
            String strategy) throws Exception {

        if (question == null || question.isBlank()) {

            throw new IllegalArgumentException(
                "Question cannot be empty."
            );
        }

        if (!List.of("single", "fixed", "adaptive")
                .contains(strategy)) {

            throw new IllegalArgumentException(
                "Invalid strategy."
            );
        }

        long start = System.nanoTime();

        double initialHeap =
            JVMMonitor.getHeapUsedMB();

        long initialGC =
            JVMMonitor.getGCCount();

        long initialGCTime =
            JVMMonitor.getGCTime();

        List<RoundResult> results =
            new ArrayList<>();

        boolean optimized = false;

        int operations = 0;
        int optimizedRounds = 0;

        String answer = "";
        String previousGenerator = "";

        int maxRounds =
            strategy.equals("single") ? 1 : 5;

        for (int round = 1;
                round <= maxRounds;
                round++) {

            String generator;
            String reviewer;
            String mode;
            String decision;

            double disagreement = -1;

            if (optimized
                    && !previousGenerator.isBlank()) {

                generator = previousGenerator;

                mode = "OPTIMIZED_REVIEW";

                optimizedRounds++;

            } else {

                generator = generateAnswer(
                    question, round
                );

                operations++;

                mode = "STANDARD_DEBATE";
            }

            previousGenerator = generator;

            if (strategy.equals("single")) {

                mode = "SINGLE_AGENT";

                reviewer = "Not executed.";

                answer = generator;

                decision = "STOP";

            } else {

                reviewer = reviewAnswer(
                    question,
                    generator,
                    round
                );

                operations++;

                var evaluation =
                    ContradictionDetector.evaluate(
                        generator,
                        reviewer
                    );

                disagreement =
                    evaluation.adjustedDisagreement();

                answer = reviewer;

                double currentCpu =
                    JVMMonitor.getCpuUsage();

                double currentHeap =
                    JVMMonitor.getHeapUsagePercent();

                if (strategy.equals("adaptive")) {

                    decision = controller.decide(
                        disagreement,
                        round,
                        currentCpu,
                        currentHeap
                    ).name();

                } else {

                    decision = "CONTINUE";
                }

                if (round == maxRounds) {

                    decision = "STOP";
                }
            }

            double cpu =
                JVMMonitor.getCpuUsage();

            double heapPercent =
                JVMMonitor.getHeapUsagePercent();

            results.add(new RoundResult(
                round,
                mode,
                generator,
                reviewer,
                answer,
                disagreement,
                Double.isFinite(cpu) ? cpu : -1,
                Double.isFinite(heapPercent)
                    ? heapPercent : -1,
                decision
            ));

            if (decision.equals("STOP")) {
                break;
            }

            optimized =
                decision.equals("OPTIMIZE");
        }

        double latency =
            (System.nanoTime() - start)
                / 1_000_000.0;

        return new DebateResult(
            question,
            strategy,
            "SIMULATION",
            results,
            answer,
            results.size(),
            operations,
            optimizedRounds,
            latency,
            JVMMonitor.getHeapUsedMB() - initialHeap,
            JVMMonitor.getGCCount() - initialGC,
            JVMMonitor.getGCTime() - initialGCTime,
            0
        );
    }

    public void run(String question)
            throws Exception {

        DebateResult result =
            execute(question, "adaptive");

        System.out.println(
            new GsonBuilder()
                .setPrettyPrinting()
                .create()
                .toJson(result)
        );
    }

    public static void main(String[] args)
            throws Exception {

        Scanner scanner =
            new Scanner(System.in);

        System.out.print(
            "Enter your question: "
        );

        String question =
            scanner.nextLine();

        new AdaptiveDebateEngine().run(question);
    }
}