void main() {
    Path source = Path.of("some_in_file.txt");
    Path target = Path.of("some_out_file.txt");
    BufferedReader in = null;
    BufferedWriter out = null;
    try {
        in = Files.newBufferedReader(source, StandardCharsets.UTF_8);
        out = Files.newBufferedWriter(target, StandardCharsets.UTF_8);

        String line;
        int number = 1;
        while ((line = in.readLine()) != null) {
            if (line.isEmpty()) {
                throw new IllegalArgumentException("строка " + number + ": пустая строка запрещена");
            }
            out.write(number + ": " + line);
            out.newLine();
            number++;
        }
    } catch (IOException e) {
        System.out.println("Ошибка при работе с файлами");
    } finally {
        try {
            if (out != null) out.close();
        } catch (IOException e) {
            System.out.println("Ошибка закрытия файла");
        } finally {
            try {
                if (in != null) in.close();
            } catch (IOException e){
                System.out.println("Ошибка закрытия файла");
            }
        }
    }
}