# Validation Rule RFER ->
(https://trailhead.salesforce.com/content/learn/modules/validation-rules/get-started-with-validation-rules)
## Use Cases for Validation Rules
### Data Format
Does your data have length, range, or format requirements? Validation rules help you keep your data clean.

### Business Process Enforcement
Records in Salesforce often go through a lifecycle. For example, a Case might start out as new, get assigned to a support agent, and get resolved. At each stage of this process, certain fields might be required or only certain values should be used.

### Compliance and Regulation
For organizations in regulated industries, such as healthcare or financial services, validation rules help ensure compliance with industry standards and regulations. These rules can be set up to verify data against specific criteria, helping organizations meet their legal and regulatory obligations.

## Create a Validation Rule
```
From Setup, click Object Manager.
Click Account.
In the left sidebar, click Validation Rules.
Click New.
Enter the following properties for your validation rule:
    From Setup, click Object Manager.
    Click Account.
    In the left sidebar, click Validation Rules.
    Click New.
*****************************8*(Please SEE VALIDATION IMAGE)******************************************************************
    Enter the following properties for your validation rule:
    Error Message: Account number must be 8 characters long [ACT001]
    Error Location: Field, Account Number
To check your formula for errors, click Check Syntax.
Click Save.
```
## Make Your Validations User-Friendly
Think of error messages as guideposts that help users navigate your validation rules.

eg: When the stage is Qualification or higher, you must enter an amount. [OPP003]

Make Sure of following POINTERS:
### Make error messages clear.
Error messages should be concise and tell the user exactly what caused the rule to be triggered and what needs to be done to fix the error
### Include a unique error code.
This error code helps you find the validation rule if a user contacts you asking for help.
### Choose the error location carefully.
Whenever possible, show the error message on a field
### Cover one scenario at a time.

## Add functions to your validation rule formula to detect if the record is new or if the account number has changed.
Suppose there is already a validation number that has less than 8 numbers when we make changes in that record then it will show error bcz of validation rule so inorder to overcome it lets make a validation rule to check whether it exist already or is new.

Here are a few functions that come in handy for targeting your validation rules to specific scenarios.

#### ISCHANGED(field_name)
Returns TRUE when a specific field has changed values.

#### ISNEW()
Returns TRUE when a record is being created

#### PRIORVALUE(field_name)
andy formula lets you see what a value used to be

## Build a Validation Rule That Detects Changes
```
From Setup, click Object Manager.
Click Opportunity.
In the left sidebar, click Validation Rules.
Click New.
Enter the following properties for your validation rule:
        Rule Name: OPP001_Close_Date_After_Today
        Description: The close date must be today or later for new opportunities or when the close date is changed.
        Error Condition Formula:
        Error Message: The close date must be today or later [OPP001]
        Error Location: Field,Close Date
AND(
  OR(
    ISNEW(),
    ISCHANGED(CloseDate)
  ),
  CloseDate<TODAY()
)
        Error Message: The close date must be today or later [OPP001]
        Error Location: Field,Close Date
Click Save
```

## Bypassing Validation Rules
A carefully designed validation rule might rarely need a bypass. 

Let’s say you’ve implemented ISCHANGED and ISNEW in your formulas. Your validation rules should only fire when data is changed to no longer meet your requirements. Typically, bypassing validation rules may be needed to correct historical data or perform data loads. 
### Create a Custom Permission
If you need to bypass a validation rule, the first step is to create a custom permission.
```
In Setup Quick Find, enter Custom Permissions.
Click Custom Permissions.
Click New.
Fill in the following information:
    Label: Bypass Lead Validation Rules
    Name: Bypass_Lead_Validation_Rules
    Description: Allows users to bypass lead validation rules.
Click Save
```
### Create a Permission Set
Now that you have a custom permission, you need to assign it to a permission set and assign the permission set to a user.
```
In Setup Quick Find, enter Permission Sets.
Click Permission Sets.
Click New.
Fill in the following information:
     Label: Bypass Lead Validation Rules
     Name: Bypass_Lead_Validation_Rules
     Description: Allows users to bypass lead validation rules.
     License: None
Click Save
On the Permission Set Overview screen, scroll down until you see Custom Permissions.
Click Custom Permissions.
Click Edit.
Add the Bypass Lead Validation Rules Custom Permission to the Enabled Custom Permissions section.
Click Save.
Click Manage Assignments.
Click Add Assignment.
Check the box next to your name.
Click Next.
Click Assign.
Click Done
```
### Create a Validation Rule with Bypass
create a validation rule on Lead that prevents users from clearing the Product Interest field once it is populated
```
From Setup, click Object Manager.
Click Lead.
In the left sidebar, click Validation Rules.
Click New.
Enter the following properties for your validation rule:
      Rule Name: LEAD002_Product_Interest_Required
      Description: Once Product Interest has been populated, it cannot be cleared.
      Error Condition Formula:
            AND(
                NOT( $Permission.Bypass_Lead_Validation_Rules ),
                NOT(ISBLANK(TEXT( PRIORVALUE( ProductInterest__c )))),
                ISBLANK( TEXT( ProductInterest__c ))
            )
      Error Message: Once Product Interest has been populated, it cannot be cleared [LEAD002]
      Error Location: Field, Product Interest
Click Save
```
#### NOT( $Permission.Bypass_Lead_Validation_Rules ): 
This condition checks if the user does not have the permission to bypass lead validation rules. If the user lacks this specific permission, the formula evaluates to true.

#### NOT(ISBLANK(TEXT(PRIORVALUE(ProductInterest__c)))) [CHECKING IF IT IS NOT BLANK FOR A PICKLIST]
This part of the formula verifies if the previous value of the ProductInterest__c field (before the current edit) is not blank. Because ProductInterest__c is a picklist, we have to use the TEXT function to be able to check if it is blank. If the previous value is not empty, the formula evaluates to true.

```
The entire formula, with the AND operator wrapping the three conditions, evaluates to true only when all the conditions are met simultaneously.

The user does not have the Bypass_Lead_Validation_Rules permission.
The previous value of the ProductInterest__c field is not blank.
The current value of the ProductInterest__c field is blank.

If all three conditions are satisfied (that is, the formula evaluates to true), the validation rule triggers, and the user will see an error message, preventing them from saving the record until the specified conditions are met. This validation rule helps ensure that when a ProductInterest__c value is changed from a non-blank value to a blank value, users must have the appropriate permission to bypass this validation or provide a new non-blank value for ProductInterest__c.
```

# Create a Contact Validation Rule in which the email should end with "@company.com"
### HINT WE WILL USE REGX() function
Here REGX stands for Regular Expression
## REGEX 
Compares a text field to a regular expression and returns TRUE if there is a match. Otherwise, returns FALSE.
A regular expression is a string used to describe a format of a string according to certain syntax rules
### REFER
![link](https://help.salesforce.com/s/articleView?id=platform.customize_functions_regex.htm&type=5)

```
NOT(ISBLANK(Email)) && 
NOT(REGEX(Email, "^[A-Za-z0-9._%+-]+@company\\.com$"))

^ → The email must start from here.
[A-Za-z0-9._%+-]+ → Matches the username part (letters, numbers, dots, etc.).
@company\.com → Matches exactly @company.com.
$ → The email must end here.
```
# REFER
[Refer](https://chatgpt.com/share/685c09d4-bee8-8003-809f-0273fddb91ed) 

# Different Type of Validations
[Refer](https://trailhead.salesforce.com/content/learn/modules/point_click_business_logic/validation_rules?trail_id=build-apps-using-no-code-tools-in-salesforce)
