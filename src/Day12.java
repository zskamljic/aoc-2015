void main() throws IOException {
    var input = Files.readString(Path.of("input12.txt"));

    var sum = sumJson(input);
    System.out.println(sum);

    part2(input);
}

int sumJson(String input) {
    var sum = 0;
    var accumulator = 0;
    var lastChar = 0;
    var negative = false;
    for (var c : input.toCharArray()) {
        if (lastChar != '"' && Character.isDigit(c)) {
            if (lastChar == '-') negative = true;
            accumulator *= 10;
            accumulator += c - '0';
        } else {
            sum += negative ? -accumulator : accumulator;
            accumulator = 0;
            negative = false;
        }
        lastChar = c;
    }
    return sum;
}

void part2(String json) {
    var object = new Parser(json).parse();
    System.out.println(sumValue(object));
}

private static int sumValue(Object object) {
    var sum = 0;
    if (object instanceof Integer i) {
        return i;
    } else if (object instanceof List<?> l) {
        for (var value : l) {
            sum += sumValue(value);
        }
    } else if (object instanceof Map<?, ?> m) {
        if (m.containsValue("red")) return 0;
        for (var value : m.values()) {
            sum += sumValue(value);
        }
    }
    return sum;
}

static class Parser {
    private String input;
    private int index;

    Parser(String input) {
        this.input = input;
        index = 0;
    }

    Object parse() {
        var c = peek();
        return switch (c) {
            case '{' -> parseObject();
            case '[' -> parseArray();
            case '"' -> parseString();
            case char d when Character.isDigit(d) || d == '-' -> parseNumber();
            default -> throw new IllegalStateException("Unexpected value: " + c + " at index " + index);
        };
    }

    Map<String, Object> parseObject() {
        var result = new HashMap<String, Object>();
        index++; // {

        while (peek() != '}') {
            var key = parseString();
            index++; // :
            var value = parse();
            result.put(key, value);
            if (peek() == ',') index++;
        }

        index++; // }
        return result;
    }

    List<Object> parseArray() {
        var result = new ArrayList<>();
        index++; // [

        while (peek() != ']') {
            result.add(parse());
            if (peek() == ',') index++;
        }

        index++; // ]
        return result;
    }

    String parseString() {
        var result = new StringBuilder();
        index++; // "
        while (peek() != '"') {
            result.append(input.charAt(index));
            index++;
        }
        index++; // "
        return result.toString();
    }

    private int parseNumber() {
        int start = index;
        do {
            index++;
        } while (Character.isDigit(input.charAt(index)));
        var numString = input.substring(start, index);
        return Integer.parseInt(numString);
    }

    char peek() {
        return input.charAt(index);
    }
}
