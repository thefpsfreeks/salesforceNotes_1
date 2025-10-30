# OOPS IN APEX
OOPS stands for object oriented programing under here every thing will revolve around object and classes
## Main conecpts of Oops
1. Object
2. Class
3. Inheritence
4. Encapsulations
5. Abstraction
6. Polymorphism
7. Anatomy of Class

### Anatomy of Objects
Any real world enity can be called as a object eg: tree, mobile, computer, pen etc.

A object has 2 parts
``` Java
1. States  The properties(Information) of Object
    eg: Color of a Phone
    It is the information about an object
    It includes variables

2. Behaviour  Basically It is what a object can do and what it is capable of doing
     eg:
     It includes Methods

```

## What is a Class?
Classes are the blueprint of defined for creating one or more objects 

Classes are blueprint for the objects and using classes we can create 1 or more object.

## Inheritence
It means that a child class is inheriting the states/variables and behviour/methods (property) of a parrent class.
``` Java
1. Inheritence is a concept in Apex class where a new class can be created by extending the current class.
2. This allows the new class to inherit the properties and behaviour of the existing class, promoting code reuse and establishment of class hirerchy.
3. Apex support only single inheritence i.e only  one class cna be extended from the already existing parrent class.
```

## Abstraction (What the object does)
Hiding everything and only letting the user/object what you gonna do.

Hiding internal (implementation) details and exposing/showing the functonality is known as abstraction 
#### eg: 
It is mostly used for the end users who are using the product.

## Polumorphism (One task different ways)
It basically means doing one single task in different ways
``` Java
When the same task is done diffrently, It is known as Polymorphism
```
eg: speaking, walking, playing football etc.

## Ecapsulation (How the object does)
It is mainly for intrenal devs who actually know how the thing happens
``` Java
Wrapping code (Putting together) and data together into a single unit is called as Encapsulation

In Salesforce a class is PERFECT example of Encapsulation 
bcz a class can have variables it cna have methods It can even refer other class so basically it can store multiple information into a single unit.

A manage package is also refereing as Encapsulation as it has some sort of data that is stored into a single unit
```
# The default access specifier for methods and variables within an Apex class is private. 

## Anatomy of a Class (IT means the fundamental Structure)
``` Java
WAYS of DECLARING A CLASS
1. <acces modifiers> with/without sharing class <Class Name>{}       
    access MODIFIERS means public,private and protected

2. <access modifier> virtual/abstract class <Class Name>{}
    eg:
    Here is a VIRTUAL CLASS
    public virtual class Marker{

    }
    Here is an ABSTRACT ClASS
    public abstract class AbsAnimal{
        public abstract void makeSount();
        public virtual void sleep(){
            System.debug('Animal is Sleeping');
        }
    }

THIS is an example of class
public class Animal {
    public String name;    // state/variable
    public Integer age;    // state/varibale
    public String color;   // state/variable
    
    public void speak(){   // behaviour/method
    }
    public void walk(){    // behaviour/method
    }
    public void sleep(){    // behaviour/method
    }
}

HERE IS THE DECLARION OF OBJECt
// <Class Name> nameofObject = (Assignment Operator i.e new it is the keyword that is used to assign any object into the heap memory) Animal(); (This is a CONSTRUCTOR ==> Animal();)
EVER CLASS HAS ITS OWN UNIQUE CONSTRUCTOR 
Animal Dog = new Animal();
System.debug(Dog);  // this print statement is used for debuging and used by devlopers this is not for end users 
// bellow image is the result of above debug
```
![debug RESULT](image-1.png)

# DEFUALT VALUE SOF VARIABLES IN SALESFORCE
``` Java
Numeric types (e.g., Integer, Double, Decimal): Default to 0 or 0.0.
Boolean types (Boolean): Default to false.
Object references (e.g., String, SObjects like Account, custom classes): Default to null.
```



