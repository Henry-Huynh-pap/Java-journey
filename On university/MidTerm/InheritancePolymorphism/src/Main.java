class Animal{
     protected String name;

     Animal(String name){
         this.name = name;
     }

     void makeSound(){
         System.out.println(name + " make sound voice");
     }
}

class Dog extends Animal{
    Dog(String name){
        super(name);
    }

    @Override
    void makeSound(){
        System.out.println(name + " gau gau");
    }
}

class Cat extends Animal{
    Cat(String name){
        super(name);
    }

    @Override
    void makeSound(){
        System.out.println(name + " meow meow");
    }
}

class Main{
    public static void main(String[] args) {
        Animal[] list = {new Dog("Lu"), new Cat("Heo"),new Animal("Wild animal")};

        for(Animal x : list){
            x.makeSound();
        }
    }
}