# Annotations
[text](https://chatgpt.com/share/688b7549-4120-8003-9e57-ffc5d95a6cbf)

## 1. @isTest
Used to mark a class or method as a test.
#### SYNATX
``` Java
@isTest
private class MyTestClass {
    @isTest
    static void testMethodOne() {
        // test logic
    }
}
```
## 2. @testSetup
Defines a method that sets up test data once for all test methods in a class.
``` Java
@testSetup
static void setupData() {
    Account acc = new Account(Name='Test');
    insert acc;
}
```
## 3. @future
Indicates a method that runs asynchronously.
``` Java
@future
public static void sendEmailAsync(String email) {
    // send email logic
}
```
## 4. @AuraEnabled
Exposes Apex Methods and properties to lightning component (Aura or LWC)
``` Java
public with sharing class AccountController {
    @AuraEnabled
    public static Account getAccount(Id accountId) {
        return [SELECT Name FROM Account WHERE Id = :accountId];
    }
}
```
