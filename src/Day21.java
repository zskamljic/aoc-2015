void main() throws IOException {
    var shop = makeShop();

    var input = Files.readAllLines(Path.of("input21.txt"));
    input = List.of("""
        Hit Points: 104
        Damage: 8
        Armor: 1""".split("\n"));

    var minCost = Integer.MAX_VALUE;
    var maxCost = 0;
    var boss = Fighter.parse(input);
    var empty = new Item(0, 0, 0);
    for (var weaponIdx = 0; weaponIdx < shop.weapons().size(); weaponIdx++) {
        var weapon = shop.weapons().get(weaponIdx);
        for (var armorIdx = -1; armorIdx < shop.armor().size(); armorIdx++) {
            var armor = armorIdx == -1 ? empty : shop.armor().get(armorIdx);
            for (var ring1Idx = -2; ring1Idx < shop.rings().size(); ring1Idx++) {
                var ring1 = ring1Idx < 0 ? empty : shop.rings().get(ring1Idx);
                for (var ring2Idx = ring1Idx + 1; ring2Idx < shop.rings().size(); ring2Idx++) {
                    var ring2 = ring2Idx == -1 ? empty : shop.rings().get(ring2Idx);

                    var totalCost = weapon.cost() + armor.cost() + ring1.cost() + ring2.cost();

                    // Only need to check cases where the new cost is less than min or more than max
                    if (totalCost >= minCost && totalCost <= maxCost) continue;

                    var player = new Fighter(100, weapon.damage() + ring1.damage() + ring2.damage(), armor.armor() + ring1.armor() + ring2.armor());
                    var result = fight(player, boss);
                    if (result && totalCost < minCost) minCost = totalCost;
                    if (!result && totalCost > maxCost) {
                        maxCost = totalCost;
                    }
                }
            }
        }
    }
    System.out.println(minCost);
    System.out.println(maxCost);
}


private Shop makeShop() {
    var inventory = """
        Weapons:    Cost  Damage  Armor
        Dagger        8     4       0
        Shortsword   10     5       0
        Warhammer    25     6       0
        Longsword    40     7       0
        Greataxe     74     8       0
        
        Armor:      Cost  Damage  Armor
        Leather      13     0       1
        Chainmail    31     0       2
        Splintmail   53     0       3
        Bandedmail   75     0       4
        Platemail   102     0       5
        
        Rings:      Cost  Damage  Armor
        Damage +1    25     1       0
        Damage +2    50     2       0
        Damage +3   100     3       0
        Defense +1   20     0       1
        Defense +2   40     0       2
        Defense +3   80     0       3""";

    var sections = inventory.split("\n\n");
    var weapons = parseItems(sections[0]);
    var armor = parseItems(sections[1]);
    var rings = parseItems(sections[2]);
    return new Shop(weapons, armor, rings);
}

private List<Item> parseItems(String listing) {
    return listing.lines()
        .skip(1)
        .map(s -> s.split("\\s\\s+"))
        .map(s -> new Item(Integer.parseInt(s[1]), Integer.parseInt(s[2]), Integer.parseInt(s[3])))
        .toList();
}

private boolean fight(Fighter player, Fighter boss) {
    var playerDamage = Math.max(1, player.damage() - boss.armor());
    var bossDamage = Math.max(1, boss.damage() - player.armor());

    var playerHits = Math.ceil(boss.hp() / (double) playerDamage);
    var bossHits = Math.ceil(player.hp() / (double) bossDamage);
    return playerHits <= bossHits;
}

record Fighter(int hp, int damage, int armor) {
    public static Fighter parse(List<String> lines) {
        return new Fighter(
            Integer.parseInt(lines.getFirst().substring(12)),
            Integer.parseInt(lines.get(1).substring(8)),
            Integer.parseInt(lines.getLast().substring(7))
        );
    }
}

record Shop(List<Item> weapons, List<Item> armor, List<Item> rings) {
}

record Item(int cost, int damage, int armor) {
}