void main() throws IOException {
    var input = Files.readAllLines(Paths.get("input18.txt"));

    Set<Point> on = new HashSet<>();
    for (var y = 0; y < input.size(); y++) {
        for (var x = 0; x < input.get(y).length(); x++) {
            if (input.get(y).charAt(x) == '#') {
                on.add(new Point(x, y));
            }
        }
    }

    part1(on);
    part2(on);
}

private void part1(Set<Point> on) {
    for (int i = 0; i < 100; i++) {
        on = step(on, false);
    }
    System.out.println(on.size());
}

private void part2(Set<Point> on) {
    for (int i = 0; i < 100; i++) {
        on = step(on, true);
    }
    System.out.println(on.size());
}

private Set<Point> step(Set<Point> on, boolean statics) {
    var next = new HashSet<Point>();
    if (statics) {
        next.add(new Point(0, 0));
        next.add(new Point(0, 100 - 1));
        next.add(new Point(100 - 1, 0));
        next.add(new Point(100 - 1, 100 - 1));
        on.addAll(next);
    }
    for (int y = 0; y < 100; y++) {
        for (int x = 0; x < 100; x++) {
            var point = new Point(x, y);
            var neighbors = point.neighbors().stream().filter(on::contains).count();
            var isOn = on.contains(point);
            if (isOn && neighbors >= 2 && neighbors <= 3) {
                next.add(point);
            } else if (!isOn && neighbors == 3) {
                next.add(point);
            }
        }
    }
    return next;
}

record Point(int x, int y) {
    List<Point> neighbors() {
        return List.of(
            new Point(x - 1, y - 1),
            new Point(x, y - 1),
            new Point(x + 1, y - 1),
            new Point(x - 1, y),
            new Point(x + 1, y),
            new Point(x - 1, y + 1),
            new Point(x, y + 1),
            new Point(x + 1, y + 1)
        );
    }
}