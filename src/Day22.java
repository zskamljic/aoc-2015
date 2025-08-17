static final Spell[] ALL_SPELLS = {
    new Spell(53, 4, 0, 0, 0, 0, 0), // Magic missile
    new Spell(73, 2, 2, 0, 0, 0, 1), // Drain
    new Spell(113, 0, 0, 7, 0, 6, 2), // Shield
    new Spell(173, 3, 0, 0, 0, 6, 3), // Poison
    new Spell(229, 0, 0, 0, 101, 5, 4) // Recharge
};

void main() throws IOException {
    var input = Files.readAllLines(Path.of("input22.txt"));
    var hp = Integer.parseInt(input.getFirst().split(" ")[2]);
    var damage = Integer.parseInt(input.getLast().split(" ")[1]);

    var part1Result = findLeastManaUsed(hp, damage, false);
    System.out.println(part1Result);
    var part2Result = findLeastManaUsed(hp, damage, true);
    System.out.println(part2Result);
}

int findLeastManaUsed(int initialBossHp, int bossDamage, boolean hardMode) {
    var leastManaUsed = Integer.MAX_VALUE;
    var stack = new ArrayDeque<State>();
    stack.push(new State(initialBossHp, 50, 500, new ArrayList<>(), true, 0));

    while (!stack.isEmpty()) {
        var currentState = stack.pop();
        var bossHp = currentState.bossHp();
        var myHp = currentState.myHp();
        var myMana = currentState.myMana();
        var activeSpells = currentState.activeSpells();
        var playerTurn = currentState.playerTurn();
        var manaUsed = currentState.manaUsed();

        if (hardMode && playerTurn) {
            myHp -= 1;
            if (myHp <= 0) {
                continue;
            }
        }

        var myArmor = 0;
        var newActiveSpells = new ArrayList<Spell>();
        for (var activeSpell : activeSpells) {
            bossHp -= activeSpell.damage();
            myHp += activeSpell.heal();
            myArmor += activeSpell.armor();
            myMana += activeSpell.mana();

            if (activeSpell.turns() > 1) {
                newActiveSpells.add(new Spell(activeSpell.manaCost(), activeSpell.damage(), activeSpell.heal(), activeSpell.armor(), activeSpell.mana(), activeSpell.turns() - 1, activeSpell.index()));
            }
        }

        if (bossHp <= 0) {
            if (manaUsed < leastManaUsed) {
                leastManaUsed = manaUsed;
            }
            continue;
        }

        if (manaUsed >= leastManaUsed) {
            continue;
        }

        if (playerTurn) {
            handlePlayerTurn(bossHp, myHp, myMana, newActiveSpells, manaUsed, stack);
        } else {
            handleBossTurn(bossHp, bossDamage, myHp, myMana, newActiveSpells, manaUsed, myArmor, stack);
        }
    }
    return leastManaUsed;
}

private static void handlePlayerTurn(
    int bossHp,
    int myHp,
    int myMana,
    List<Spell> newActiveSpells,
    int manaUsed,
    Deque<State> stack
) {
    for (var spell : ALL_SPELLS) {
        var spellAlreadyActive = false;
        for (var activeSpell : newActiveSpells) {
            if (activeSpell.index() == spell.index()) {
                spellAlreadyActive = true;
                break;
            }
        }

        if (spell.manaCost() <= myMana && !spellAlreadyActive) {
            var nextActiveSpells = new ArrayList<>(newActiveSpells);
            nextActiveSpells.add(spell);
            stack.push(new State(bossHp, myHp, myMana - spell.manaCost(), nextActiveSpells, false, manaUsed + spell.manaCost()));
        }
    }
}

private static void handleBossTurn(
    int bossHp,
    int bossDamage,
    int myHp,
    int myMana,
    List<Spell> newActiveSpells,
    int manaUsed,
    int myArmor,
    Deque<State> stack
) {
    var damageToPlayer = myArmor - bossDamage;
    if (damageToPlayer >= 0) {
        damageToPlayer = -1;
    }
    myHp += damageToPlayer;
    if (myHp > 0) {
        stack.push(new State(bossHp, myHp, myMana, newActiveSpells, true, manaUsed));
    }
}

record Spell(int manaCost, int damage, int heal, int armor, int mana, int turns, int index) {
}

record State(int bossHp, int myHp, int myMana, List<Spell> activeSpells, boolean playerTurn, int manaUsed) {
}