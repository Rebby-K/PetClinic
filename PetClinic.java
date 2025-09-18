package Unit2.U2Assignments;

public class PetClinic {
    public static void main(String[] args) {
        Pet pet1 = new Pet("Buddy", "Dog", 5, 35.0);
        Pet pet2 = new Pet("Luna", "Cat", 3, 9.5);
        //Nothing appears in terminal because there is no code that displays the info
        pet1.displayInfo();
        //The display info regarding pet1 appeared
        pet2.displayInfo();
        //Both pets show up

        pet1.makeSound();
        //"Buddy says Woof!"
        pet2.makeSound();
        //Each pet made the right sound

        pet1.setAge(6);
        System.out.println(pet1.getName() + " is now " + pet1.getAge() + " years old");

        pet1.setWeight(-10);
        //"Weight must be positive"

        /*
        Reflection Questions:

        1. We make attributes private instead of public to ensure that variables cannot be accessed directly from outside the class

        2. Method's name, the number of type parameters, and the type and kind of its formal parameters

        3. Getters provide safe read-only access to the variables while setters control how data is changed

        4. We add if statements to some setters to gather outputs under certain circumstances

        5. It will refer to the current object, where the parameter is also named the same as the object

        6. Prevent the instance variables from being correctly initialized, leading to variable shadowing and potentially creating objects with an incorrect or incomplete state
         */
    }



}