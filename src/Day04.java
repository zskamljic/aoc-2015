void main() throws NoSuchAlgorithmException, IOException {
    var md5 = MessageDigest.getInstance("MD5");

    var input = Files.readString(Path.of("input04.txt")).trim();
    var format = HexFormat.of();
    mine(md5, input, format, 5);
    mine(md5, input, format, 6);
}

void mine(MessageDigest md5, String input, HexFormat format, int zeroes) {
    var prefix = "0".repeat(zeroes);
    for (int i = 1; ; i++) {
        md5.reset();
        var hashed = md5.digest((input + i).getBytes());
        var hex = format.formatHex(hashed);
        if (hex.startsWith(prefix)) {
            System.out.println(i);
            break;
        }
    }
}
