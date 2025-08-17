private static final Pattern LINE = Pattern.compile("(\\w+) would (gain|lose) (\\d+) happiness units by sitting next to (\\w+)\\.");

void main() throws IOException {
    var input = Files.lines(Path.of("input13.txt"));

    var entries = input.map(Entry::parse).toList();
    var names = entries.stream().map(Entry::name).distinct().toList();
    part1(entries, names);
    part2(entries, names);
}

private void part2(List<Entry> entries, List<String> names) {
    names = new ArrayList<>(names);
    names.add("myself");
    part1(entries, names);
}

private void part1(List<Entry> entries, List<String> names) {
    var matrix = new int[names.size()][names.size()];
    for (var entry : entries) {
        var i1 = names.indexOf(entry.name());
        var i2 = names.indexOf(entry.other());
        matrix[i1][i2] = entry.add ? entry.count() : -entry.count();
    }

    var indices = IntStream.range(0, matrix.length).toArray();
    tryAllArrangements(indices, matrix);
}

private void tryAllArrangements(int[] people, int[][] matrix) {
    var maximum = arrange(people, matrix);

    int i = 0;
    var indices = new int[people.length];
    while (i < people.length) {
        if (indices[i] < i) {
            swap(people, i % 2 == 0 ? 0 : indices[i], i);
            var currentScore = arrange(people, matrix);
            if (currentScore > maximum) {
                maximum = currentScore;
            }
            indices[i]++;
            i = 0;
        } else {
            indices[i] = 0;
            i++;
        }
    }
    System.out.println(maximum);
}

void swap(int[] paths, int i, int j) {
    var temp = paths[i];
    paths[i] = paths[j];
    paths[j] = temp;
}

private int arrange(int[] indices, int[][] matrix) {
    var sum = 0;
    for (int i = 0; i < indices.length; i++) {
        var leftIndex = i - 1;
        if (leftIndex < 0) leftIndex = indices.length - 1;
        var left = matrix[indices[i]][indices[leftIndex]];
        var right = matrix[indices[i]][indices[(i + 1) % indices.length]];
        sum += left + right;
    }
    return sum;
}

record Entry(String name, boolean add, int count, String other) {
    public static Entry parse(String line) {
        var matcher = LINE.matcher(line);
        matcher.find();
        var name = matcher.group(1);
        var add = "gain".equals(matcher.group(2));
        var count = Integer.parseInt(matcher.group(3));
        var other = matcher.group(4);
        return new Entry(name, add, count, other);
    }
}
