void main() {
    try(DemoResource a = new DemoResource("A");
        DemoResource b = new DemoResource("B")){
        System.out.println("тело try");
        throw new IllegalStateException("Сбой в работе");
    } catch (RuntimeException e){
        System.out.println("catch: " + e.getMessage());
    } finally {
        System.out.println("finally");
    }
    System.out.println("Программа продолжается");
}