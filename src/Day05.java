void main() throws IOException {
    var input = Files.readAllLines(Path.of("input05.txt"));
    var nice = input.stream().filter(this::isNice).count();
    System.out.println(nice);

    var nice2 = input.stream().filter(this::isNice2).count();
    System.out.println(nice2);
}

boolean isNice(String input) {
    var hasDouble = false;
    var characters = input.toCharArray();
    var vowels = 0;
    var previous = 0;
    for (var c : characters) {
        var hasDisallowed = false;
        switch (c) {
            case 'a', 'e', 'i', 'o', 'u' -> vowels++;
            case 'b' -> hasDisallowed = previous == 'a';
            case 'd' -> hasDisallowed = previous == 'c';
            case 'q' -> hasDisallowed = previous == 'p';
            case 'y' -> hasDisallowed = previous == 'x';
        }
        if (hasDisallowed) return false;
        if (c == previous) hasDouble = true;
        previous = c;
    }
    return vowels >= 3 && hasDouble;
}

boolean isNice2(String input) {
    var pairs = input.chars()
        .mapToObj(i -> (char) i)
        .gather(Gatherers.windowSliding(2))
        .toList();
    var seen = new HashMap<List<Character>, Integer>();
    var hasRepeat = false;
    for (int i = 0; i < pairs.size(); i++) {
        if (!seen.containsKey(pairs.get(i))) {
            seen.put(pairs.get(i), i);
            continue;
        }
        var firstSeen = seen.get(pairs.get(i));
        if (i > firstSeen + 1) {
            hasRepeat = true;
            break;
        }
    }
    if (!hasRepeat) return false;

    return input.chars()
        .mapToObj(i -> (char) i)
        .gather(Gatherers.windowSliding(3))
        .anyMatch(w -> Objects.equals(w.getFirst(), w.getLast()));
}
