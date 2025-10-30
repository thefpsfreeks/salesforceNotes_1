# METHODS in salesforce
``` Java
[Access Modifier] [Return Type] methodName([Parameter List]){
    // Method body
    [return statement]; // Optional return statement
}
public void displayInfo (String name, Integer age) {
    System.debug('Name: ' + name);
    System.debug('Age:' + age);
}
```
## Acces Modifier
It is used to define the visablity of a method by default it is set to private

If it is not specified by default it is set to private.

## Retun type
What that method is going to return to the operating System it is not necessary that every method has a return type 

If the method does not need to return any thing use void. It is not compulsory to use
``` Java
public Integer calculateSum(){/* Method of body */}

If return type is string we have to specify it in that METHOD

public String print(){return 'Hi I am BAYMAX!!'}

```
## Parameter List
The information that we passing to that method to perform a particular task 
A list of input parameters enclosed in parentheses.

## Method Body
It is block of code enclosed by curly braces.

## Return Statement
If a method has return type other than void, It must include a return statement with an expression of the correct data type.
``` Java
You cannot write any further statements as soon as u reach return the CODE IS ENDED

public Integer sum(Integer a, Integer b){return a+b;}
```

# TYPES OF METHODS

## 1. Instance/Object Methods
These are methods that are associated with an instance(Object) of a class and can be called on that instance.
1. Associated with object
2. Can be defined both outer and inner class
3. They are defined everytime a new object of the class is created.
``` Java
WHAT EVEER we have done already where we MAKE A CLASS then we declare a OBJECT of Class inside DEUBG it is all object methods
```

## 2. Static(Class) Methods ()
Static methods are not associated with an instance of a class and can be called on the class itself. They used to perform actions that do not require an instance of a class.

EVERYTHING IS SAME ONLY diff is that we add static keyboard before the RETURN TYPE.
1. Associated with Apex Class
2. Only allowed in outer class
3. As soon as the class is called the methods will be initialized
4. Does not take part in VIEW STATE of any VF PAGE.
``` Java
public calss ExampleClass{
    public static String Address='123, Main Street';  // THIS IS A STATIC VARIABLE
    public static void sayHello(){
        System.debug('Hi');
    }
}
// Calling of a static methods(in DEBUG)
ExampleClass.sayHello();
System.debug(ExampleClass.address());   // Syntax to call a static variable
```
```
SO BASICALLY in Static we can call the METHODS DIRECTLY instead of declaring a variable while calling it and then
calling that variable then method name.

A STATIC METHOD CANNOT CALL A NON STATIC METHOD

BUT

WE CAN CALL a static METHOD from a non-static method
```

# PASS BY VALUE/ PASS BY REFERENCE
The terms "pass by value" and "pass by reference" refer to the mechanism by which arguments are passed to functions or methods.

## PASS BY VALUE(MOSTLY USED FOR Primitive datatypes)
If I have a variable and if I pass that varibale to another method and that value of that varibale is getting changed inside that method then the variable that is called is not getting impacted
1. Mainly used for Primitive datatypes like Boolean,String,Long,Integer etc.
2. Changes to the parameter inside the method do not affect the original variable outside the class.
``` Java
void modifyValue(Integer x){
    x=x+1;
    System.debug(x);   // OUTPUT 6 (VALUE CHANGED)
}

Integer num=5;
modifyValue(num);    // OUTPUT 6
System.debug(num);   // Output will be 5 (VALUE UN CHANGEd)
```
## PASS BY REFERENCe 
If I have a variable and if I pass that varibale to another method and that value of that varibale is getting changed inside that method then the variable that is called is also getting changed.
1. Mainly used for NON-PRimitive Datatypes like Objects, Collection and sObjects, a reference to object is passed in it.
2. Changes made to the object's properties or elements inside the method are reflected in the original object outside the method.
``` Java
void modifyList(List<Integer> myList){
    myList.add(3);
    System.debug(numbers);   // OUTPUT => {1,2,4,3}
}
List<Integer> numbers = new List<Integer>{1,2,4};
modifyList(numbers);         // OUTPUT => {1,2,4,3}
System.debug(numbers);       // OUTPUT => {1,2,4,3}
```