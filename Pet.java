package Unit2.U2Assignments;

public class Pet {
    private String name;
    private String species;
    private int age;
    private double weight;
    static int counter;

    public Pet(String name, String species, int age, double weight) {
        this.name = name;
        this.species = species;
        this.age = age;
        this.weight = weight;
        counter++;
    }
    public String getName() {
        return name;
    }
    public String getSpecies() {
        return species;
    }
    public int getAge() {
        return age;
    }
    public double getWeight() {
        return weight;
    }
    public static int getCounter() {
        return counter;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Age cannot be negative.");
        }
    }
    public void setWeight(double weight) {
        if (weight >= 0) {
            this.weight = weight;
        } else {
            System.out.println("Weight must be positive.");
        }
    }

    public void makeSound() {
        if (species.equals("Dog")) {
            System.out.println(name + " says Woof!");
        } else if (species.equals("Cat")) {
            System.out.println(name + " says Meow!");
        } else {
            System.out.println(name + " makes a sound");
        }
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age + " years");
        System.out.println("Weight: " + weight + " lbs");
        System.out.println("We have " + counter + " pets");
    }

}
