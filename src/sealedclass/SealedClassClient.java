void main() {
    IO.println("1. Sealed class helps in restricting the other class to extend the same.");
    IO.println("2. Keyword sealed helps in identify the Sealed class, permits keyword helps in identifying which sub class can extend the same.");
    IO.print("""
                    Eg: public sealed class Vehicle permits Car, Truck{}
               """); 
    IO.println("3. The sub-class of sealed class should mark them either final or non-sealed or sealed");
    IO.print("""
                    Eg: 
                        a. public sealed class Car extends Vehicle permits FlyingCar{} - Car is sealed and can only be extended by FlyingCar
                        b. public final class FlyingCar extends Car{} - FlyingCar is final class and cann't be extended further.
                        c. public non-sealed class Truck extends Vehicle{} - Truck is non-sealed class and can be extended further.
              """);
    IO.println("4. Adding abstract keyword in super sealed class will require implementation of all abtract method, in sub class, which are present in super class.");          
    IO.println("5. Same is the case with sealed interface.");          


}