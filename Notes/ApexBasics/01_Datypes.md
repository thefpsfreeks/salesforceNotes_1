# Datatypes in Apex
## Primitive Data Types
These are fundamental building block and represent single values.
``` Java
1. Integer (Represend 32-bit whole number)
    Integer myInteger = 42;

2. Long (Represenets a 65-bit whole number used for large)
    Long myLong = 4200000000L;
    
3. Decimal (Represenets a 64-bit whole number with a decimal points)
    Decimal myDecimal = 123.45;

4. Double (Represents a 64-bit number with a decimal point suitable for floationg point calculations how computers perform arithmetic operations on numbers with decimal points (like 3.14 or -0.007))
    Double myDouble = 98.76;

5, Boolean (Represents value in true or false)
   Boolean myBool = true;

6. Date (Represents a date value without a time)
   Date todayDate = Date.today();

7. DateTime (Represends a date value with a time)
   DateTime todayDateTime = DateTime.now();

8. Time (Represents a Specific Time)
    Time meetingTime = Time.newInstance(9, 0, 0, 0); // 9:00 AM

9. String (Represents a set of charecters)
    String a= 'Hello' ;

10. ID (Represents a unque 15 chareter ot 18- Charecter ID in Salesforce)
    ID recordId = '001xxxxxxxxxxxxxxx';

11. Blob (Represents a Binary Data)
    Blob myBlob = Blob.valueOf('Binary');

```

## sObject Data Types
Represents any object that can be stored in the Salesforce platform database. (e.g., MyCustomObject__c)
``` Java
Account acc = new Account(Name='Test Account');
sObject genericObj = acc; // generic form

```

## Collections Data Types
Collections store multiple values 
``` Java
1. List (Represents a ordered collection and can contain duplicates)
    List<String> name = new List<String>();
    List<String> name = new List<String>{'Alice','Bob','Ram'};

2. Set (Unordered collection and cannot contain duplicates)
    Set<Id> accountIds = new Set<Id>();
    Set<Integer> numb = new Set<Integer>{1,2,3};

3. Map (Represents a collection of key-value pair where EACH Key is Unique and maps to a corresponding value)
    Map<Id , Account> accMap = new Map<Id, Account>();
    Map<String, Integer> ages = new Map<String, Integer>{'Alice' => 30, 'Bob' => 25};
```
![alt text](image.png)