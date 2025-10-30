# MY first code
Open in Anonymous window
Open in debug window
``` Java
Integer x=5,y=5;
Integer z=x+y;
System.debug(z);
```
When we will go to logs we can see the debug result

We do not prefer anonymous window because whatevern code that is writter that it cant be saved 

#### I have made a class like this 
``` Java
public class Rectangle {
    public void area(){
        Decimal l=5.2,b=6;
        Decimal a=l*b;
        System.debug('Area is '+a);
        
    }
}
```
Now I am calling this class inside debug of devloper console like this
``` Java
Rectangle rec=new Rectangle();   // Instnce creation
rec.area();                     //calling the method
```
## Constructors in Apex
Constructors are varoables that have same name as the class

They are executed automatically when a class is instantiated

2 Types:

Default and Paremetrized
``` Java
public class ConstructorRectangle {
    Decimal l,b;
    // Constructor is Made this normal cunstructor
    public ConstructorRectangle(){
        l=10;
        b=20;
    }
    public void area(){
        Decimal a=l*b;
        System.debug('Area is '+a);
        
    }
    public void peri(){
        Decimal p=2*(l+b);
        System.debug('Perimiter is '+ p);
    }
}
```
``` Java
// Paremetrised constructor
public ConstructorRectangle(Decimal l,Decimal b){
        l=10;
        b=20;
    }
```
#### Calling the function in debug
``` Java
ConstructorRectangle rec=new ConstructorRectangle();
rec.area();
rec.peri();
```

### Static vs Non static methods
#### Static Method
These method cannot access instance varaible Directly 
``` Java
public class RectangleStatic {
    Decimal l;
    Decimal b;
    public RectangleStatic(Decimal l,Decimal b){
        l=30;
        b=20;
    }
    public static void area(){   // Static Cannot Access Instance variable directly like this so this will thro a error
        Decimal Area;
        Area = l*b;
        System.debug('Area is '+ Area);
    }
}
```
using static we can directly call the function in the debug
``` Java
RectangleStatic.area();
```
```
# For Self Practice
1. Create a class to calculate Area & Perimeter of a Square.
a. Using static methods
b. Using non-static methods
c. Using non-static methods along with constructor
```