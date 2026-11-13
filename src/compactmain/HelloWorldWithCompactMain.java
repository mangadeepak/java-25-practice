private String welcomeMessage = "Hello World, inside Compact Java Class";

void main() {

    IO.println(welcomeMessage);
    IO.println("As main is no more static hence instance variable can be accessed directly inside main. \nPlease check welcomeMessage variable");

}