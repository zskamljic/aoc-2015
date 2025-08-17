void main() throws IOException {
    var values = Files.lines(Path.of("input24.txt"))
        .mapToInt(Integer::parseInt)
        .toArray();

    System.out.println(solve(values, 3));
    System.out.println(solve(values, 4));
}

long solve(int[] values, int numGroups) {
    int total = Arrays.stream(values).sum();
    int groupSize = total / numGroups;

    for (int size = 1; size <= values.length; size++) {
        var combinations = combinations(values, size);
        var candidates = new ArrayList<Long>();

        for (var combination : combinations) {
            int sum = combination.stream().mapToInt(Integer::intValue).sum();
            if (sum == groupSize) {
                long entanglement = combination.stream().mapToLong(i -> i).reduce(1, (a, b) -> a * b);
                candidates.add(entanglement);
            }
        }

        if (!candidates.isEmpty()) {
            return Collections.min(candidates);
        }
    }
    return -1; // if no group found
}

List<List<Integer>> combinations(int[] list, int size) {
    var result = new ArrayList<List<Integer>>();
    combineRecurse(list, size, 0, new ArrayList<>(), result);
    return result;
}

void combineRecurse(int[] list, int size, int start, List<Integer> current, List<List<Integer>> result) {
    if (current.size() == size) {
        result.add(new ArrayList<>(current));
        return;
    }
    for (int i = start; i < list.length; i++) {
        current.add(list[i]);
        combineRecurse(list, size, i + 1, current, result);
        current.removeLast();
    }
}