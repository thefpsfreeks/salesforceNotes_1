# USe of OldMap
Trigger.oldMap it is a context variable that returns a Map contaning the old version of sObject 
#### Trigger.oldMap is accessible in the following trigger events:
1. before update: Access the data before the update is committed.
2. after update: Access the data before the update is committed, but it only provides the old values.
3. before delete: Access the data before the record is deleted.
4. after delete: Access the data before the record is deleted, but it only provides the old values.