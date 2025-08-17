void main() throws IOException {
    var input = Files.readString(Path.of("input19.txt"));

    var parts = input.split("\n\n");
    var rules = Arrays.stream(parts[0].split("\n"))
        .map(s -> s.split(" => "))
        .toList();

    var starter = parts[1].trim();

    part1(rules, starter);
    part2(rules, starter);
}

private static void part1(List<String[]> rules, String starter) {
    var seen = new HashSet<String>();
    for (var rule : rules) {
        int lastIndex = starter.indexOf(rule[0]);
        while (lastIndex != -1) {
            var newStr = starter.substring(0, lastIndex) + rule[1] + starter.substring(lastIndex + rule[0].length());
            seen.add(newStr);
            lastIndex = starter.indexOf(rule[0], lastIndex + 1);
        }
    }
    System.out.println(seen.size());
}

private void part2(List<String[]> rules, String molecule) {
    var min = IntStream.range(0, 10_000)
        .map(_ -> solveBackwards(rules, molecule))
        .min()
        .orElseThrow();
    System.out.println(min);
}

private int solveBackwards(List<String[]> rules, String molecule) {
    var steps = 0;
    var shuffledRules = new ArrayList<>(rules);
    Collections.shuffle(shuffledRules);

    while (!"e".equals(molecule)) {
        var matchedRule = false;
        for (var rule : shuffledRules) {
            var index = molecule.indexOf(rule[1]);
            if (index != -1) {
                molecule = molecule.substring(0, index) + rule[0] + molecule.substring(index + rule[1].length());
                steps++;
                matchedRule = true;
                break;
            }
        }
        if (!matchedRule) break;
    }

    if ("e".equals(molecule)) return steps;

    return Integer.MAX_VALUE;
}