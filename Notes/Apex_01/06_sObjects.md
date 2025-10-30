# What are sObjects??
sObject stand for Salesforce Object

You can access Salesforce records and their fields directly from Apex. Every record in Salesforce is natively represented as an sObject in Apex.

![sObject of Account](image.png)

### Create sObject Variables
To create an sObject, you need to declare a variable and assign an sObject instance to it. The data type of the variable is the sObject type.
``` Java
Account acct = new Account(Name='Acme');
```
##### For custom objects and custom fields, the API name always ends with the __c suffix. For custom relationship fields, the API name ends with the __r suffix
[text](https://trailhead.salesforce.com/content/learn/modules/apex_database/apex_database_sobjects)
### Create sObjects and Adding Fields
Before you can insert a Salesforce record, you must create it in memory first as an sObject. Like with any other object, sObjects are created with the (new) operator:
``` Java
Account acct = new Account();
```
The API object name becomes the data type of the sObject variable in Apex. In this example, Account is the data type of the acct variable.

The account reffred by acct variable will be empty bcz we have not populated any of its fields yet 
##### there are 2 ways to add fields
1. Through Constructor

``` Java
The fastest way to add fields is to specify them as name-value pairs inside the constructor. For example, this statement creates a new account sObject and populates its Name field with a string value.

Account acct = new Account(Name='Acme');

Here a Example that gonna populate other fields also in Account Object

Account acct = new Account(Name='Acme', Phone='(415)555-1212', NumberOfEmployees=100);

```
2. By using dot notation
``` Java
We can add fields even use Dot NOTATION like this:

Account acct = new Account();
acct.Name = 'Acme';
acct.Phone = '(415)555-1212';
acct.NumberOfEmployees = 100;

```
## Work with the Generic sObject Data Type
Variables that are declared by Generic sObjects data type can reference any Salesforce record, whether it is standard or custom object record.
``` Java
This is how to assign a GENERIC sObject to a varaible

sObject sobj1 = new Account(Name='Trailhead');
sObject sobj2 = new Book__c(Name='Workbook 1');

```
### Casting a Generic sObject

``` Java
// Cast a generic sObject to an Account
Account acct = (Account)myGenericSObject;
// Now, you can use the dot notation to access fields on Account
String name = acct.Name;
String phone = acct.Phone;
```

