package defaults;

@SuppressWarnings("unused")
public class MultipleInterfaceExample implements Interface1, Interface2, Interface3 {

    public void methodA() {
        System.out.println("==== Inside methodA() of Class MultipleInterfaceExample ===");
    }

    public static void main(String[] args) {
        System.out.println("Example to show how clild class/iterface methods take precidence over parent class");
        MultipleInterfaceExample obj = new MultipleInterfaceExample();
        obj.methodA();
        obj.methodB();
        obj.methodC();
    }

}
