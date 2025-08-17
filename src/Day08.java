void main() throws IOException {
    var input = Files.lines(Path.of("input08.txt"));

    var beforeLen = 0;
    var decoded = 0;
    var encoded = 0;
    var lines = input.toList();
    for (var line : lines) {
        beforeLen += line.length();
        var unescaped = line.replace("\\\\", "A")
            .replace("\\\"", "B")
            .replaceAll("\\\\x\\w{2}", "C");
        decoded += unescaped.length() - 2;
        var escaped = line.replace("\\", "\\\\")
            .replace("\"", "\\\"");
        encoded += escaped.length() + 2;
    }
    System.out.println(beforeLen - decoded);
    System.out.println(encoded - beforeLen);
}
