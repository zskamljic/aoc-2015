void main() throws IOException {
    var password = Files.readString(Path.of("input11.txt"));

    var digits = password.toCharArray();
    for (int i = 0; i < 2; i++) {
        do {
            digits = increment(digits);
        } while (!straight(digits) || !hasPairs(digits));
        System.out.println(new String(digits));
    }
}

char[] increment(char[] digits) {
    int index = digits.length - 1;
    var carry = false;
    // Increment first 'i', 'o', 'l' occurrences, reset after it to 'a'
    int firstInvalid = -1;
    for (int i = 0; i < digits.length; i++) {
        if (digits[i] == 'i' || digits[i] == 'o' || digits[i] == 'l') {
            digits[i]++;
            firstInvalid = i;
            break;
        }
    }
    if (firstInvalid != -1) {
        Arrays.fill(digits, firstInvalid + 1, digits.length, 'a');
    }
    do {
        carry = false;
        digits[index]++;
        if (digits[index] > 'z') {
            digits[index] = 'a';
            index--;
            carry = true;
        }
        if (digits[index] == 'i' || digits[index] == 'o' || digits[index] == 'l') {
            digits[index]++;
        }
    } while (carry && index >= 0);

    return digits;
}

boolean straight(char[] characters) {
    for (int i = 0; i < characters.length - 2; i++) {
        if (characters[i] + 1 == characters[i + 1] && characters[i + 1] + 1 == characters[i + 2]) return true;
    }
    return false;
}

boolean hasPairs(char[] digits) {
    var firstPair = -1;
    for (int i = 0; i < digits.length - 1; i++) {
        if (digits[i] == digits[i + 1]) {
            if (firstPair == -1) firstPair = i;
            else if (i >= firstPair + 2) return true;
        }
    }
    return false;
}
