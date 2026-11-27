/** Common abstraction for all pi estimators. Estimators ONLY compute pi; the runner measures time. */
public interface PiEstimator {
    double estimatePi(SimulationConfig config);

    String getName();
}
