# Trigger
Trigger is a set of code that is writter in apex language that executes everytime when delate, update, create and undelete (DML Operation) happen on specific salesforce objects such as Account, Contact etc.
``` Java
trigger AccountTrigger on Account (before insert, after insert){
    for(Account acc: Trigger.new){
        acc.Name = acc.Name + '- Verified'; 
    }
}
```
1. It runs automatically whenever a DML operation happen on an object.
2. We cannot control the order of execution of triggeres and they cannot be directly called as they are Systamtically Invoked.
3. IT is preffered to make only a single trigger per object.

# Handler Class
Handler class is a custom Apex class that consist of the actual logic that has to be done inside a trigger. Instead of writting the logic directly inside the trigger we delegate it to writing inside a Handler class it helps in keeping the trigger clean and keeping the move logic inside different apex classes.
``` Java
// Trigger
trigger AccountTrigger on Account(before insert, before update){
    AccountHandler.handleBeforeInsertOrUpdate(Trigger.new);
}
// Handler Class
public class AccountHandler {
    public static void handleBeforeInsertOrUpdate(List<Account> accList){
        for(Account acc : accList){
            if(String.isBlank(acc.Name)){
                acc.Name='Default Name';
            }
        }
    }
}
```
1. It helps in keeping the code clean
2. Also helps in code reusablity as we can call the class whenever we want even in the new Triggers.
