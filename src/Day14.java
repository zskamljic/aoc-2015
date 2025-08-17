private static final Pattern DEER = Pattern.compile("\\w+ can fly (\\d+) km/s for (\\d+) seconds, but then must rest for (\\d+) seconds\\.");

void main() throws IOException {
    var lines = Files.lines(Paths.get("input14.txt"));

    var deers = lines.map(Deer::parse).toList();

    var distances = new int[deers.size()];
    var recovery = new int[deers.size()];
    var running = new int[deers.size()];
    var points = new int[deers.size()];
    for (int second = 0; second < 2503; second++) {
        for (int i = 0; i < deers.size(); i++) {
            var deer = deers.get(i);
            if (recovery[i] > 0) {
                recovery[i]--;
            } else {
                running[i]++;
                distances[i] += deer.speed();
                if (running[i] >= deer.endurance()) {
                    recovery[i] = deer.recovery();
                    running[i] = 0;
                }
            }
        }
        var max = Arrays.stream(distances).max().orElseThrow();
        for (int i = 0; i < deers.size(); i++) {
            if (distances[i] == max) points[i]++;
        }
    }
    Arrays.stream(distances).max().ifPresent(System.out::println);
    Arrays.stream(points).max().ifPresent(System.out::println);
}

record Deer(int speed, int endurance, int recovery) {
    static Deer parse(String line) {
        var matcher = DEER.matcher(line);
        matcher.find();

        var speed = Integer.parseInt(matcher.group(1));
        var endurance = Integer.parseInt(matcher.group(2));
        var recovery = Integer.parseInt(matcher.group(3));

        return new Deer(speed, endurance, recovery);
    }
}