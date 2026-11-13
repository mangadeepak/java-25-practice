void main() {
    AnimalService animalService = new AnimalService();
    Cat cat = new Cat("Kitty", "brown");
    Dog dog = new Dog("Scooby", "black");
    Cat catWithoutName = new Cat(null, "brown");
    Dog dogWithoutName = new Dog(null, "black");

    IO.println("=========== Calling retrieveNameNormal() =========");
    IO.println(animalService.retrieveNameNormal(null));
    IO.println(animalService.retrieveNameNormal(cat));
    IO.println(animalService.retrieveNameNormal(dog));

    IO.println("=========== Calling retrieveNameWithRecordPattern() =========");
    IO.println(animalService.retrieveNameWithRecordPattern(null));
    IO.println(animalService.retrieveNameWithRecordPattern(cat));
    IO.println(animalService.retrieveNameWithRecordPattern(dog));

    IO.println("=========== Calling retrieveNameWithGaurdedPattern() =========");
    IO.println(animalService.retrieveNameWithGaurdedPattern(null));
    IO.println(animalService.retrieveNameWithGaurdedPattern(cat));
    IO.println(animalService.retrieveNameWithGaurdedPattern(dog));
    IO.println(animalService.retrieveNameWithGaurdedPattern(catWithoutName));
    IO.println(animalService.retrieveNameWithGaurdedPattern(dogWithoutName));


}