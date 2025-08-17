private static final Pattern INGREDIENT = Pattern.compile("\\w+: capacity (-?\\d+), durability (-?\\d+), flavor (-?\\d+), texture (-?\\d+), calories (-?\\d+)");

void main() throws IOException {
    var lines = Files.lines(Paths.get("input15.txt"))
        .map(Ingredient::parse)
        .toList();

    var max = generateCombinations(lines.size())
        .parallel()
        .mapToLong(a -> score(lines, a))
        .max()
        .orElseThrow();
    System.out.println(max);
    max = generateCombinations(lines.size())
        .parallel()
        .filter(a -> has500cal(lines, a))
        .mapToLong(a -> score(lines, a))
        .max()
        .orElseThrow();
    System.out.println(max);
}

boolean has500cal(List<Ingredient> ingredients, int[] combination) {
    var sum = 0;
    for (int i = 0; i < ingredients.size(); i++) {
        if (combination[i] == 0) continue;
        sum += ingredients.get(i).calories() * combination[i];
    }
    return sum == 500;
}

long score(List<Ingredient> ingredients, int[] combination) {
    var capacity = 0L;
    var durability = 0L;
    var flavor = 0L;
    var texture = 0L;
    for (int i = 0; i < ingredients.size(); i++) {
        var ingredient = ingredients.get(i);
        if (combination[i] == 0) continue;

        var count = combination[i];
        capacity += count * ingredient.capacity();
        durability += count * ingredient.durability();
        flavor += count * ingredient.flavor();
        texture += count * ingredient.texture();
    }
    return Math.max(capacity, 0) * Math.max(durability, 0) * Math.max(flavor, 0) * Math.max(texture, 0);
}

Stream<int[]> generateCombinations(int n) {
    var array = new int[n];
    var combinations = new ArrayList<int[]>();
    iterate(combinations, array, 0);
    return combinations.stream();
}

void iterate(List<int[]> combinations, int[] array, int index) {
    var currentSum = 0;
    for (int i = 0; i < index; i++) currentSum += array[i];

    for (int i = 0; i <= 100 - currentSum; i++) {
        var copy = Arrays.copyOf(array, array.length);
        copy[index] = i;
        if (index == array.length - 1) {
            if (i + currentSum == 100) combinations.add(copy);
        } else {
            iterate(combinations, copy, index + 1);
        }
    }
}

record Ingredient(int capacity, int durability, int flavor, int texture, int calories) {
    static Ingredient parse(String line) {
        var matcher = INGREDIENT.matcher(line);
        matcher.find();
        var capacity = Integer.parseInt(matcher.group(1));
        var durability = Integer.parseInt(matcher.group(2));
        var flavor = Integer.parseInt(matcher.group(3));
        var texture = Integer.parseInt(matcher.group(4));
        var calories = Integer.parseInt(matcher.group(5));

        return new Ingredient(capacity, durability, flavor, texture, calories);
    }
}