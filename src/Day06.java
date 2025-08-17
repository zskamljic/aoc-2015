private static final Pattern INSTRUCTION = Pattern.compile("(turn on|toggle|turn off) (\\d+),(\\d+) through (\\d+),(\\d+)");

void main() throws IOException {
    var input = Files.lines(Path.of("input06.txt"));

    var instructions = input.map(INSTRUCTION::matcher)
        .map(m -> {
            m.find();
            return m;
        })
        .map(m -> new Instruction(Switch.fromString(m.group(1)), Bounds.parse(m)))
        .toList();

    var lights = new BitSet();
    var scores = new int[1000 * 1000];
    for (var instruction : instructions) {
        switch (instruction.type()) {
            case ON -> instruction.bounds().allPoints().forEach(bitIndex -> {
                lights.set(bitIndex);
                scores[bitIndex]++;
            });
            case OFF -> instruction.bounds().allPoints().forEach(bitIndex -> {
                lights.clear(bitIndex);
                scores[bitIndex] = Math.max(scores[bitIndex] - 1, 0);
            });
            default -> instruction.bounds().allPoints().forEach(bitIndex -> {
                lights.flip(bitIndex);
                scores[bitIndex] += 2;
            });
        }
    }
    System.out.println(lights.cardinality());
    System.out.println(Arrays.stream(scores).sum());
}

record Instruction(Switch type, Bounds bounds) {
}

record Bounds(int x, int y, int x2, int y2) {
    public static Bounds parse(Matcher matcher) {
        return new Bounds(
            Integer.parseInt(matcher.group(2)),
            Integer.parseInt(matcher.group(3)),
            Integer.parseInt(matcher.group(4)),
            Integer.parseInt(matcher.group(5))
        );
    }

    public List<Integer> allPoints() {
        var points = new ArrayList<Integer>();
        for (int i = x; i <= x2; i++) {
            for (int j = y; j <= y2; j++) {
                points.add(j * 1000 + i);
            }
        }
        return points;
    }
}

private enum Switch {
    ON,
    TOGGLE,
    OFF;

    public static Switch fromString(String s) {
        return switch (s) {
            case "turn on" -> ON;
            case "turn off" -> OFF;
            case "toggle" -> TOGGLE;
            default -> throw new IllegalArgumentException("Unknown switch: " + s);
        };
    }
}
