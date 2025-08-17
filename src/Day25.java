void main() throws IOException {
    var instructions = Files.readString(Path.of("input25.txt"));
    var parts = instructions.split("\\s");

    int y = -1;
    int x = -1;

    for (var part : parts) {
        if (part.matches("\\d+[,.]")) {
            int intValue = Integer.parseInt(part.substring(0, part.length() - 1));
            if (y == -1) {
                y = intValue;
                continue;
            }
            x = intValue;
            break;
        }
    }

    var codeIndex = IntStream.range(0, x + y - 1).sum() + x - 1;

    var code = 20151125L;
    for (int i = 0; i < codeIndex; i++) {
        code = nextCode(code);
    }

    System.out.println(code);
}

long nextCode(long current) {
    return current * 252533 % 33554393;
}