void main() throws IOException {
    var input = Files.lines(Path.of("input17.txt"));

    var numbers = input.mapToInt(Integer::parseInt).toArray();

    var combinations = findCombinations(numbers);
    System.out.println(combinations.size());
    var minCount = combinations.stream()
        .mapToInt(List::size)
        .min()
        .orElseThrow();
    System.out.println(combinations.stream().filter(l -> l.size() == minCount).count());
}

private List<List<Integer>> findCombinations(int[] numbers) {
    var combinations = new ArrayList<List<Integer>>();
    combinations.add(new ArrayList<>());

    var finalized = new ArrayList<List<Integer>>();
    for (int number : numbers) {
        var newCombinations = new ArrayList<>(combinations);
        for (var combination : combinations) {
            var currentSum = combination.stream().mapToInt(i -> i).sum() + number;

            var newCombination = new ArrayList<>(combination);
            newCombination.add(number);
            if (currentSum == 150) {
                finalized.add(newCombination);
            } else if (currentSum < 150) {
                newCombinations.add(newCombination);
            }
        }
        combinations = newCombinations;
    }
    return finalized;
}