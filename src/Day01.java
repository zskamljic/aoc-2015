void main() throws IOException {
    var input = Files.readString(Path.of("input01.txt"));

    part1(input);
    part2(input);
}

void part1(String input) {
    var result = input.chars().map(c -> c == '(' ? 1 : -1)
        .sum();
    System.out.println(result);
}

void part2(String input) {
    var current = 0;
    var chars = input.toCharArray();
    for (int i = 0; i < chars.length; i++) {
        if (chars[i] == '(') current++;
        else if (chars[i] == ')') current--;

        if (current < 0) {
            System.out.println(i + 1);
            return;
        }
    }
}