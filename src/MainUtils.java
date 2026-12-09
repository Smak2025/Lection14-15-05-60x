void main() {
    Path path = Path.of("data", "input.txt");
    try {
        List<String> lines = Files.readAllLines(path);
        for (var line: lines) {
            System.out.println(line);
        }
    } catch (IOException e) {
        System.out.println("Ошибка чтения");
    }
    try{
        System.out.println("Повторное чтение файла через readString");
        String s = Files.readString(path, StandardCharsets.UTF_8);
        System.out.println(s);
    } catch (IOException e) {
        System.out.println("Ошибка чтения файла");
    }
    // Files.writeString(targetFile, text);
    // Files.write(targetFile, lines);
}