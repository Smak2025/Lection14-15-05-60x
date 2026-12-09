void main() {
    Path p = Path.of("data", "numbers.bin");
    try (DataOutputStream out = new DataOutputStream(Files.newOutputStream(p))){
        out.writeInt(12345);
        System.out.println("Размер файла: " + Files.size(p) + " байт");
    } catch (IOException e) {
        System.err.println("Ошибка при работе с файлом" + e.getMessage());
    }
    Path p2 = Path.of("data", "text.txt");
    try (var out = new BufferedWriter(Files.newBufferedWriter(p2))){
        out.write("12345");
        out.flush();
        System.out.println("Размер файла: " + Files.size(p2) + " байт");
    } catch (IOException e) {
        System.err.println("Ошибка при работе с файлом" + e.getMessage());
    }
    try (DataInputStream in = new DataInputStream(Files.newInputStream(p))){
        int x = in.readInt();
        System.out.println("x = " + x);
    } catch (IOException e) {
        System.err.println("Ошибка чтения файла данных");
    }
}