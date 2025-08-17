private static final Pattern SIZE = Pattern.compile("(\\d+)x(\\d+)x(\\d+)");

void main() throws IOException {
    var input = Files.readAllLines(Path.of("input02.txt"));

    var totalSurface = 0;
    var totalRibbon = 0;
    for (var line : input) {
        var matcher = SIZE.matcher(line);
        matcher.find();
        var x = Integer.parseInt(matcher.group(1));
        var y = Integer.parseInt(matcher.group(2));
        var z = Integer.parseInt(matcher.group(3));

        var a = x * y;
        var b = y * z;
        var c = x * z;
        var surface = 2 * (a + b + c);
        var slack = Math.min(a, Math.min(b, c));
        totalSurface += surface + slack;
        a = 2 * (x + y);
        b = 2 * (y + z);
        c = 2 * (x + z);
        var ribbon = Math.min(a, Math.min(b, c));
        totalRibbon += ribbon;
        System.out.println("Bow: " + (x * y * z));
        totalRibbon += x * y * z;
    }
    System.out.println(totalSurface);
    System.out.println(totalRibbon);
}
