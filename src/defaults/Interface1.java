package defaults;

public interface Interface1 {

    default public void methodA() {
        System.out.println("==== Inside methodA() of Interface1 ===");
    }
}
