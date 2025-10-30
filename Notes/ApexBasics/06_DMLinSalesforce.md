# DML in Salesforce
It inlcudes Update, Delete, Insert and Restoring Data.
1. Insert(Create)
2. Update
3. Upsert
You can either insert or update an existing record in one call.To determine whether a record already exists, the upsert statement or Database method uses the record’s ID as the key to match records, a custom external ID field, or a standard field with the idLookup attribute set to true.
``` Java
3 Things gonna HAPPEN
    1. If the Key isnt Matched then a New Record is Created
    2. If the Key is Matched once then existing object record is Updated
    3. If Ket is Matched multiple Times , Then a ERROE Message is given and object record is not inserted or updated.

Account[] acctsList = [SELECT Id, Name, BillingCity FROM Account WHERE BillingCity = 'Bombay'];
for (Account a : acctsList) {
    a.BillingCity = 'Mumbai';
}
Account newAcct = new Account(Name = 'Acme', BillingCity = 'San Francisco');
acctsList.add(newAcct);
try {
    upsert acctsList;
} catch (DmlException e) {
    // Process exception here
}
```
4. Delete 
5. Undelete
6. Merge
## insert Statement(insert accList;) VS Databse.insert METHODS(Databse.insert(accList,false);)
The basic diff b/w insert adn database.insert
``` 
Suppose you want to insert only 1 Acc thne we can make a object for the Account then insert that account normally 
BUT if we want to insert 10 accounts then we gonna insert those account to a List and then add that List(Account) But while inserting 1 Reccord gets denied due to validation or some other reason what will happen that
All the 9 record that successfully got Inserted will also get rolled back.
THAT WHERE database.insert COMES into Action
So basically databse.insert take 2 parameters i.e List(of sObjetc) and allOrNone(It is BOOLEAN)
So it allows you to partially insert any record
```
### Creating a new AACC USING Apex
``` Java
Account acc= new Account(name = 'Apex Class');
insert acc;

THIS IS HOW TO CREATE A Acc
```
### Updating a Acc using APex
``` Java
Account acc = [SELECT id,Name from Account WHERE Name = 'Apex Class' LIMIT 1]; // FETCHING THE DESIRED Acc Using LIMIT 1 bcz we are not making a List
acc.Name = 'Apex Class(Updated)';
System.debug(acc); // Account:{Id=001gL00000I5WuXQAV, Name=Apex Class(Updated)}
update acc;
```
### Inserting Multiple acc using Apex
``` Java
List <Account> accList =  new List<Account>();
Account acc = new Account(Name = 'Insert 1');
accList.add(acc);
Account acc2 = new Account(Name = 'Insert 2');
accList.add(acc2);
System.debug(accList);
insert accList;
```
### Inserting Multiple Acc in Apex (USE CASE of database.insert)
``` Java
List <Account> accList =  new List<Account>();
Account acc = new Account(Name = 'Insert 1');
accList.add(acc);
Account acc2 = new Account();
accList.add(acc2);
System.debug(accList);
insert accList;  // NO INSERT will happen
database.insert(accList,false); // false indicates that all the correct records will gonna get inserted
```
# PRACCTICE 
## 1. Write a method to update the Account record you previously inserted. Change the Account Name to 'Updated Account'.
``` Java
public static void updates(){
        Account acc = [SELECT Id,Name from Account WHERE Name ='Insert 12'];
        acc.Name = 'Updated Insert 12';
        update(acc);
    }
```
## 2. Write a method to undelete a previously deleted Contact record.
``` Java
public static void undo(){
        Account acc= [Select Name from Account WHERE Name = 'Insert 2'AND IsDeleted = TRUE all rows];
        // delete(acc);
        System.debug('Account Deleted');
        undelete(acc);
    }
```
## 3. Write a method to insert a new Opportunity record with a specified amount. If the amount is greater than $100,000, update the associated Account's 'High_Value_Account_c' checkbox to true.
``` Java
public static void highValue(){
        List<Opportunity> oppList = [SELECT Id,Name,High_Value_Account__c,Amount FROM Opportunity];
        System.debug(oppList);
        for(Opportunity opp : oppList){
            if(opp.Amount > 100000){
                opp.High_Value_Account__c = true;
            }else{
                opp.High_Value_Account__c = false;
            }
        }
        if(!oppList.isEmpty()){    // Check for Empty whether oppList is EMPTY or Not.As if it will be empty then we cannot use DML as it will throw ERROR
            update oppList;
        }
    }
```
# FULL CODE
``` Java
public class DML {
    public static void updates(){
        Account acc = [SELECT Id,Name from Account WHERE Name ='Insert 12'];
        acc.Name = 'Updated Insert 12';
        update(acc);
    }
    public static void undo(){
        Account acc= [Select Name from Account WHERE Name = 'Insert 2'AND IsDeleted = TRUE all rows];
        // delete(acc);
        System.debug('Account Deleted');
        undelete(acc);
    }
    public static void highValue(){
        List<Opportunity> oppList = [SELECT Id,Name,High_Value_Account__c,Amount FROM Opportunity];
        System.debug(oppList);
        for(Opportunity opp : oppList){
            if(opp.Amount > 100000){
                opp.High_Value_Account__c = true;
            }else{
                opp.High_Value_Account__c = false;
            }
        }
        if(!oppList.isEmpty()){    // Check for Empty whether oppList is EMPTY or Not.As if it will be empty then we cannot use DML as it will throw ERROR
            update oppList;
        }
    }
}
```
## 4. Write a method to insert a new Task record for a given Contact. If the Task Status is "Completed", update the related Contact’s Last_Task_Completed__c date field with today’s date.
``` Java
 public class scn {
    public static void Scen(){
        List<Task> tkList = [SELECT Id,Subject,Status from Task];
        System.debug(tkList);
        Task tk = new Task(Subject='Task Created',Status ='Completed',WhoId ='003gL0000088nWnQAI'); //ActivityDate = '22-4-2025'
        insert tk;
        String a=tk.WhoId;
        System.debug(a);
        List<Contact> conList = [Select Id,Name,Last_Task_Completed__c from Contact WHERE Id = :a];
        conList[0].Last_Task_Completed__c = Date.today();
        System.debug('List of Contacts is: ' + conList);
        
        
    }      
}
```
## 5. Acc if industry is media then ratting becmomes hot.
