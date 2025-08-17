void main() throws IOException {
    var input = Integer.parseInt(Files.readString(Path.of("input20.txt")));

    var presents = new int[input / 10];
    var presents2 = new int[input / 10];

    for (int e = 1; e < input / 10; e++) {
        int visits = 0;
        for (int i = e; i < input / 10; i += e) {
            if (presents[i] == 0) presents[i] = 10;
            presents[i] += e * 10;

            if (visits < 50) {
                if (presents2[i] == 0) presents2[i] = 11;
                presents2[i] += e * 11;
                visits++;
            }
        }
    }

    int part1 = -1;
    for (int i = 1; i < presents.length; i++) {
        if (presents[i] >= input) {
            part1 = i;
            break;
        }
    }
    System.out.println(part1);

    int part2 = -1;
    for (int i = 1; i < presents2.length; i++) {
        if (presents2[i] >= input) {
            part2 = i;
            break;
        }
    }
    System.out.println(part2);
}