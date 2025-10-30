# Record builder flow
It is replacement of workflow or process builder.
## Diff b/w Screen and record triggered flow
Screen flow is basically used to place UI on front end wheereas in record triggered flow everything happen in backend such as if you want to update,delete or insert a new record you will use it only. AND everything iwll happen in backend

### Secenario 
![alt text](image-7.png)

in Screen flow we manually created  a variable called as recordId 

but in case of record triggered flow it is already available by the name of:
#### $record

## Before Save and After Save in RTF
In Salesforce Record-Triggered Flows, you can choose to run the flow Before Save or After Save, and each has different use cases and capabilities

### Before Save
It runs just before the record is saved to the databae.

#### Use Case:
1. Updating fields on the same record that's being saved.
2. Example: Auto-populate a Full Name field by combining First Name and Last Name before saving.

#### Cannot:
1. Create related records.
2. Send emails.
3. Access values of other records via Lookup unless queried with Get Records.
4. Launch subflows.
```
Always prefer Before Save for simple field updates—it runs faster and consumes fewer resources.
```

### After Save
Immediately after the record is saved to the database.

#### Use Cases:
1. Creating Related Records
2. Sending Email or notifications
3. Using DML operations, like Create/Update/Delete on other records.
4. Invoking Subflows, Apex, or Platform Events

## Imemediately and Asynchronously path
Immediately mean the path will run as soon as the record is created i.e the path is not executed the record will not be commited sucessfully in the org.

Asynchrounsly means your record will be comitted in the database and asynchronus will be runing in later stages when the resources are available. 
Usually in API calling we use Asynchronous path

## Types of Get Record
### Update Triggerd Record
### Update Related Record

Loop Element is always used in a collection
## Scenario
Upon Account Phone update, update all related contacts phone number as well.
    Without using Loop Element(all the contact realted to that list will have same phone number)
    Using Loop Element

## Login Flow
If you login to salesforce and want to apply a validation rule then you have to use it.

## Scenario
1. Create two record types named as "Partner Case" and "Customer Case" on Case Object. On creation of Case populate the total number of Partner Case and Customer Case on Account object. Create Custom Fields labeled "Total Customer Case" and "Total Partner Case" on Account.
2. Delete the opportunity when its stage is set to closed-lost.
3. Apply Validation Rule based on Existing Record Data using Record Triggered Flow.(We are going to check for duplicate rule)