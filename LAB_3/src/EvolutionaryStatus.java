public enum EvolutionaryStatus {
    EXTINCT("вымерший"),
    EXISTING("существующий"),
    AT_EVOLUTION_ORIGINS("у истоков эволюции"),
    ANCIENT_TROPICAL_SEA_STAR("древняя тропическая морская звезда");

    private final String description;

    EvolutionaryStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return description;
    }
}
