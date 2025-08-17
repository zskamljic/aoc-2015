void main() throws IOException {
    var input = Files.lines(Path.of("input07.txt"));

    var gates = new HashMap<String, Gate>();
    input.forEach(line -> {
        var parts = line.split(" -> ");
        var name = parts[1];
        if (parts[0].matches("\\w+")) {
            gates.put(name, new Gate.Wire(parts[0]));
        } else if (parts[0].startsWith("NOT")) {
            gates.put(name, new Gate.Not(parts[0].substring(4)));
        } else {
            var components = parts[0].split(" ");
            var op = switch (components[1]) {
                case "AND" -> Op.AND;
                case "OR" -> Op.OR;
                case "LSHIFT" -> Op.LSHIFT;
                case "RSHIFT" -> Op.RSHIFT;
                default -> throw new IllegalArgumentException("Invalid gate: " + components[1]);
            };
            var gate = new Gate.BinOp(components[0], op, components[2]);
            gates.put(name, gate);
        }
    });

    var cache = resolve(gates);
    var a = cache.get("a");
    System.out.println(a);

    gates.put("b", new Gate.Wire(Integer.toString(a)));
    cache = resolve(gates);
    a = cache.get("a");
    System.out.println(a);
}

private Map<String, Integer> resolve(Map<String, Gate> gates) {
    var cache = new HashMap<String, Integer>();
    var stack = new ArrayDeque<String>();
    stack.push("a");
    while (!stack.isEmpty()) {
        var current = stack.pop();
        if (cache.containsKey(current)) continue;

        if (current.matches("\\d+")) {
            cache.put(stack.peek(), Integer.parseInt(current));
            continue;
        }

        var gate = gates.get(current);
        switch (gate) {
            case Gate.Wire(var o) -> {
                if (cache.containsKey(o)) {
                    cache.put(current, cache.get(o));
                } else {
                    stack.push(current);
                    stack.push(o);
                }
            }
            case Gate.Not(var o) -> {
                if (cache.containsKey(o)) {
                    cache.put(current, ~cache.get(o));
                } else {
                    stack.push(current);
                    stack.push(o);
                }
            }
            case Gate.BinOp(var left, var op, var right) -> {
                var leftValue = resolve(cache, left);
                var rightValue = resolve(cache, right);

                if (leftValue == null || rightValue == null) stack.push(current);
                if (leftValue == null) stack.push(left);
                if (rightValue == null) stack.push(right);

                if (leftValue != null && rightValue != null) {
                    cache.put(current, op.reduce(leftValue, rightValue));
                }
            }
        }
    }
    return cache;
}

private Integer resolve(Map<String, Integer> cache, String left) {
    if (left.matches("\\d+")) return Integer.parseInt(left);
    return cache.get(left);
}

sealed interface Gate {
    record Wire(String to) implements Gate {
    }

    record BinOp(String left, Op op, String right) implements Gate {
    }

    record Not(String gate) implements Gate {
    }
}

enum Op {
    AND((a, b) -> a & b), OR((a, b) -> a | b), LSHIFT((a, b) -> a << b), RSHIFT((a, b) -> a >> b);

    private final IntBinaryOperator reducer;

    Op(IntBinaryOperator reducer) {
        this.reducer = reducer;
    }

    public int reduce(int a, int b) {
        return reducer.applyAsInt(a, b);
    }
}
