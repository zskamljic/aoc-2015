void main() throws IOException {
    var input = Files.readString(Path.of("input03.txt"));

    walk(input, false);
    walk(input, true);
}

void walk(String input, boolean swap) {
    int x = 0;
    int y = 0;
    int altX = 0;
    int altY = 0;

    var visited = new HashSet<Point>();
    visited.add(new Point(x, y));
    for (var c : input.toCharArray()) {
        switch (c) {
            case '>' -> x++;
            case '<' -> x--;
            case '^' -> y--;
            case 'v' -> y++;
        }
        visited.add(new Point(x, y));
        if (swap) {
            var tmp = altX;
            altX = x;
            x = tmp;
            tmp = altY;
            altY = y;
            y = tmp;
        }
    }
    System.out.println(visited.size());
}

record Point(int x, int y) {
}
