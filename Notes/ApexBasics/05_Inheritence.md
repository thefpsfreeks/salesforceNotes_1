# Inheritence in Apex(We use extends keyword near class name to extend it)
Inheritence is a concept in which one class can extend the methods and properties of another class which is knows as parrent class which is knows as parrent class.
1. It is a concept in which a new class is craeted by extending an existing class.
2. This allows the new class to inherrit the properties and behaviours of existing class, promoting code reuse and establishment of class hirerchy.
3. APex support single inheritence meaning that a class can extend only one other class.

There are 2 WAYS TO ACHIVE INHERITENCE
1. Using Vitual Class
2. Using Abstract class
``` Java
public abstract class Animal(){
    public abstract void makeSound();

    public void sleep(){
        System.debug('Animal is Sleeping');
    }
}
public class Dog extends Animal(){
    public override void makeSound(){
        System.debug('Dog is barking');
    }
}
