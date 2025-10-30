# Trigger
## Different Events in trigger
There are mainly 7 types of events in trigger
``` Java
1. before insert : Executes before a new record is saved.  (We use it when want to make changes on same object)
2. after insert : Exceutes after a new record is saved.(There will be Id generated inside trigger.new)
3. before update : Runs before an existing record is saved. (We use it when want to make changes on same object)
4. after update : Runs after an existing record is saved. (We can use Id here but in before we cant. It is used for relationship b/w objects)
5. before delete : Executes before a record is deleted.  (We use it when want to make changes on same object)
6. after delete : Executes after a record is deleted. (We can use Id here but in before we cant. It is used for relationship b/w objects)
7. after undelete : Runs after a record is restored from Recycle bin.
```
# System.Trigger class
All triggers define implicit variables that allow developers to access run-time context. These variables are contained in the System.Trigger class.
1. New
2. New
### 1. If Account Industry is Media then update ratting as Hot
``` Java
public class scn {
    public static void Sc(List<Account> accList){
        System.debug('Entered the Class   AccList is:' + accList);
        for(Account acc: accList){
            if(acc.Industry == 'Media'){
                acc.Rating = 'Hot';
            }
        }
        System.debug('after the loop  AccList is:' + accList);     
    }
}
trigger UpdateAccRatting on Account(before insert){
    if(trigger.isBefore && trigger.isinsert){
        System.debug('Trigger Started');
        scn.Sc();

    }
}
```
### 2. Write a trigger on Account, when an account is inserted, automatically account billing address should populate into the account shipping address.

### 3. Write a trigger on Account, when a account is inserted related a account is made.
THIS IS NOT A GOOD PRACTICE bcz DML is inside loop so to fix it we will make a list
``` Java
public static void relContc(List <Account> accList){
        System.debug('Class is Started');
        for(Account acc:accList){
            Id accId = acc.Id;
            Contact conc =  new Contact(LastName = 'Trigg Test',AccountId = accId);
            System.debug('Before using create');
            insert conc;
        }
        System.debug('Class is Ended');
    }
```
``` Java
public static void relContc(List <Account> accList){
        System.debug('Class is Started');
        List<Contact> contacts = new List<Contact>();
        for(Account acc:accList){
            Id accId = acc.Id;
            Contact conc =  new Contact(LastName = 'Trigg Test',AccountId = accId);
            System.debug('Before using create');
            conctacts.add(conc);
        }
        insert conctacts;
        System.debug('Class is Ended');
    }
```

### 4. Write a trigger on Account that if number of contact is the number of contact that will be automatically created for that Account
``` Java
trigger trigg4 on Account (after insert) {
    if(trigger.isAfter && trigger.isInsert){
        Decimal n;
        Id newId;
        for(Account acc:trigger.new){
            n = acc.Total_Contact__c;
            newId = acc.Id;
        }
        List<Contact> conList =  new List<Contact>();
        for(Integer i=0;i<n;i++){
            Contact con = new Contact();
            con.AccountId = newId;
            con.LastName = 'Contact Number ' + (i+1) ;
            conList.add(con);
        }
        System.debug(conList);
        if(!conList.isEmpty()){
            insert(conList);
        }
    }
}
```
