package defaults;

public interface Interface2 extends Interface1{

    default public void methodB() {
        System.out.println("==== Inside methodB() of Interface2 ===");
    }

    default public void methodA() {
        System.out.println("==== Inside methodA() of Interface2 ===");
    }

}
