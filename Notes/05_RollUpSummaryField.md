# Roll-Up Summary Fields
A read-only field that displays the sum, minimum, or maximum value of a field in a related list or the record count of all records listed in a related list.

While formula fields calculate values using fields within a single record 
Roll Up Summary Field is used to calculate values from related records

You can create roll-up summary fields that automatically display a value on a master record based on the values of records in a detail record.

You can perform different types of calculations with roll-up summary fields. Such as:

You can count the number of detail records related to a master record or calculate the sum, minimum value, or maximum value of a field in the detail records for example you might want:

A custom account field that calculates the total of all related pending opportunities.
A custom order field that sums the unit prices of products that contain a description you specify.

## Defining a Roll-Up Summary Field
Since they are basesd on Master-Detail Relationship ,it’s useful to review object relationships before creating a roll-up summary field.

You define a roll-up summary field on the object that is on the master side of a master-detail relationship
For example, you can create a roll-up summary field on the Account object, summarizing related opportunities:

## Creating a Roll Up Summary Field
```
From Setup, open Object Manager and click Account.
On the left sidebar, click Fields & Relationships.
Click New.
Choose the Roll-Up Summary field type, and click Next.
For Field Label, enter Sum of Opportunities and click Next.
The Summarized Object is the detail object that you want to summarize. Choose Opportunities.

Choose the SUM Roll-up type and choose Amount as the Field to Aggregate. If you're unable to see Amount in Field to Aggregate, disable the Advanced Currency Management in your Currency Setup.

Click Next, Next, and Save.
```