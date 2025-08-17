private static final Pattern PARSER = Pattern.compile("^(\\w+) to (\\w+) = (\\d+)$");

void main() throws IOException {
    var input = Files.lines(Path.of("input09.txt"));

    var routes = input.map(Route::parse).toList();
    var uniquePlaces = routes.stream()
        .mapMulti((BiConsumer<Route, Consumer<String>>) (r, c) -> {
            c.accept(r.from);
            c.accept(r.to);
        })
        .distinct()
        .toList();
    var matrix = new int[uniquePlaces.size()][uniquePlaces.size()];
    for (var route : routes) {
        var fromIdx = uniquePlaces.indexOf(route.from());
        var toIdx = uniquePlaces.indexOf(route.to());
        matrix[fromIdx][toIdx] = route.distance();
        matrix[toIdx][fromIdx] = route.distance();
    }

    var indices = IntStream.range(0, uniquePlaces.size()).toArray();
    findAllPaths(indices, matrix);
}

void findAllPaths(int[] paths, int[][] matrix) {
    var shortest = travel(paths, matrix);
    var longest = shortest;

    int i = 0;
    var indices = new int[paths.length];
    while (i < paths.length) {
        if (indices[i] < i) {
            swap(paths, i % 2 == 0 ? 0 : indices[i], i);
            var currentDistance = travel(paths, matrix);
            if (currentDistance < shortest) {
                shortest = currentDistance;
            }
            if (currentDistance > longest) {
                longest = currentDistance;
            }
            indices[i]++;
            i = 0;
        } else {
            indices[i] = 0;
            i++;
        }
    }
    System.out.println(shortest);
    System.out.println(longest);
}

void swap(int[] paths, int i, int j) {
    var temp = paths[i];
    paths[i] = paths[j];
    paths[j] = temp;
}

int travel(int[] paths, int[][] matrix) {
    var sum = 0;
    for (int i = 0; i < paths.length - 1; i++) {
        sum += matrix[paths[i]][paths[i + 1]];
    }
    return sum;
}

record Route(String from, String to, int distance) {
    public static Route parse(String s) {
        var matcher = PARSER.matcher(s);
        matcher.find();
        return new Route(matcher.group(1), matcher.group(2), Integer.parseInt(matcher.group(3)));
    }
}
