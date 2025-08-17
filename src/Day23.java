void main() throws IOException {
    var instructions = Files.lines(Path.of("input23.txt"))
        .map(Instruction::parse)
        .toList();

    part1(instructions);
    part2(instructions);
}

private void part1(List<Instruction> instructions) {
    var result = execute(0, instructions);
    System.out.println(result);
}

private void part2(List<Instruction> instructions) {
    var result = execute(1, instructions);
    System.out.println(result);
}

int execute(int a, List<Instruction> instructions) {
    int b = 0;

    int pc = 0;
    while (pc < instructions.size()) {
        var instruction = instructions.get(pc);
        switch (instruction) {
            case Instruction.Half(var isB) -> {
                if (isB) b /= 2;
                else a /= 2;
            }
            case Instruction.Triple(var isB) -> {
                if (isB) b *= 3;
                else a *= 3;
            }
            case Instruction.Increment(var isB) -> {
                if (isB) b += 1;
                else a += 1;
            }
            case Instruction.Jump(var offset) -> {
                pc += offset;
                continue;
            }
            case Instruction.JumpEven(var isB, var offset) -> {
                if (!isB && (a & 1) == 0 || isB && (b & 1) == 0) {
                    pc += offset;
                    continue;
                }
            }
            case Instruction.JumpOne(var isB, var offset) -> {
                if (!isB && a == 1 || isB && b == 1) {
                    pc += offset;
                    continue;
                }
            }
        }
        pc++;
    }
    return b;
}

sealed interface Instruction {
    static Instruction parse(String string) {
        var parts = string.split(" ");
        var instruction = parts[0];
        var isB = parts[1].equals("b");

        return switch (instruction) {
            case "hlf" -> new Half(isB);
            case "tpl" -> new Triple(isB);
            case "inc" -> new Increment(isB);
            case "jmp" -> new Jump(Integer.parseInt(parts[1]));
            case "jie" -> new JumpEven(isB, Integer.parseInt(parts[2]));
            case "jio" -> new JumpOne(isB, Integer.parseInt(parts[2]));
            case null, default -> throw new IllegalArgumentException();
        };
    }

    record Half(boolean a) implements Instruction {
    }

    record Triple(boolean a) implements Instruction {
    }

    record Increment(boolean a) implements Instruction {
    }

    record Jump(int offset) implements Instruction {
    }

    record JumpEven(boolean a, int offset) implements Instruction {
    }

    record JumpOne(boolean a, int offset) implements Instruction {
    }
}