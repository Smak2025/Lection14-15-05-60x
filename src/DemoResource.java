public class DemoResource implements AutoCloseable {
    private final String name;

    public DemoResource(String name) {
        this.name = name;
        System.out.println("открыт " + name);
    }

    public void work() {
        System.out.println("работа " + name);
    }

    @Override
    public void close() {
        System.out.println("закрыт " + name);
    }
}
