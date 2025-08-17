void main() throws IOException {
    var input = Files.readString(Path.of("input10.txt"));

    for (int i = 0; i < 50; i++) {
        input = lookSay(input);
        if (i == 39) {
            System.out.println(input.length());
        }
    }
    System.out.println(input.length());
}

String lookSay(String input) {
    var lastCount = 1;
    var lastChar = input.charAt(0);

    var output = new StringBuilder();
    for (int i = 1; i < input.length(); i++) {
        var currentChar = input.charAt(i);
        if (currentChar == lastChar) {
            lastCount++;
            continue;
        }

        output.append((char) ('0' + lastCount));
        output.append(lastChar);

        lastChar = currentChar;
        lastCount = 1;
    }
    output.append((char) ('0' + lastCount));
    output.append(lastChar);

    return output.toString();
}
