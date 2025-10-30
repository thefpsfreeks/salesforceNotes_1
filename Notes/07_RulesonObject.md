#### There are 2 types of Rules Majorly
Matching Rules define the criteria for identifying potential duplicate record

While Duplicate Rules determine what actions Salesforce should take when duplicates are found based on those criteria

## Duplicate Rule
Duplicate Rule: Prevent creation of duplicate records.
It shows either warning or block record creation and updation in case of duplicates. 
We can create reports on duplicate records as well.

### Data Security
It means Restrict access of records to diffrent diffrent users

Enforce sharing rules: The matching rule compares only records that the user has access to, and the resulting list of possible duplicates includes only records the user has access to.

Bypass sharing rules: The matching rule compares all records, regardless of user access, but the resulting list of possible duplicates includes only records the user has access to.

## Diff B/w Matching rule and entry conditions
Entry condition is used when we specify any entry condition thta if a condition full fills then only that record is considered if it does not match then that record will not be considered for duplicate


