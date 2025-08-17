void main() throws IOException {
    var counts = """
        children: 3
        cats: 7
        samoyeds: 2
        pomeranians: 3
        akitas: 0
        vizslas: 0
        goldfish: 5
        trees: 3
        cars: 2
        perfumes: 1
        """.lines()
        .map(l -> l.split(": "))
        .collect(Collectors.toMap(v -> v[0], v -> Integer.parseInt(v[1])));

    var sues = Files.lines(Paths.get("input16.txt"))
        .map(l -> l.split("([:,]) "))
        .map(l -> Arrays.stream(l)
            .skip(1)//"Sue <number>
            .gather(Gatherers.windowFixed(2)) // <key>: <value>,
            .collect(Collectors.toMap(List::getFirst, v -> Integer.parseInt(v.getLast().replace(",", "")))))
        .toList();

    part1(sues, counts);
    part2(sues, counts);
}

private void part1(List<Map<String, Integer>> sues, Map<String, Integer> counts) {
    for (int i = 0; i < sues.size(); i++) {
        if (hasSame(counts, sues.get(i))) {
            System.out.println(i + 1);
            break;
        }
    }
}

private void part2(List<Map<String, Integer>> sues, Map<String, Integer> counts) {
    for (int i = 0; i < sues.size(); i++) {
        if (hasRequirements(counts, sues.get(i))) {
            System.out.println(i + 1);
            break;
        }
    }
}

boolean hasSame(Map<String, Integer> requirements, Map<String, Integer> candidate) {
    for (var entry : candidate.entrySet()) {
        if (!Objects.equals(requirements.get(entry.getKey()), entry.getValue())) return false;
    }
    return true;
}

private boolean hasRequirements(Map<String, Integer> requirements, Map<String, Integer> candidate) {
    for (var entry : candidate.entrySet())
        switch (entry.getKey()) {
            case "cats", "trees" -> {
                if (entry.getValue() <= requirements.getOrDefault(entry.getKey(), 0)) return false;
            }
            case "pomeranians", "goldfish" -> {
                if (entry.getValue() >= requirements.getOrDefault(entry.getKey(), 0)) return false;
            }
            default -> {
                if (!Objects.equals(requirements.get(entry.getKey()), entry.getValue())) return false;
            }
        }

    return true;
}