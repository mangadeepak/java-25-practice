package defaults;

public interface Interface3 extends Interface2{

    default public void methodC() {
        System.out.println("==== Inside methodC() of Interface3 ===");
    }

}
