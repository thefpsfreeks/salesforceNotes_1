# DataManagement in Sales Force
## Importing Data
Upload Data from Sales force

There are 2 methods for importing data into salesforce
### Data Import Wizard:
It can be acessed through setup menu used to add Data to common object(OBJECTS CREATED by Salesforce)
It is used when you need to upload less than 50000 Records.
It is uesed to insert,update and upsert the data
It has Simple Parameter that is used to map field names in imported file with field names in salesforce

### Data Loader
It can be used through either user interface or command line 
It can be used by cliets it used to upload data upto 150 Million records of any data type from file or from database connection
```
In this latter case, you need to specify data sources, field mappings, and other parameters via configuration files.
Hence it makes it possible to automate the import process using API CALLS
```
![Diagram](./image2.png)

### Cleaning Data for Import
Refer video down here 
(https://trailhead.salesforce.com/content/learn/modules/lex_implementation_data_management/lex_implementation_data_import?trail_id=force_com_admin_beginner)

### Steps to use Data Import Wizard
```
1. Start the wizard.
    a)From Setup, enter Data Import Wizard in the Quick Find box, then select Data Import Wizard. 
    b)Review the information provided on the welcome page, then click Launch Wizard!

2. Choose the data that you want to import.
    a)To import accounts, contacts, leads, solutions, person accounts, or campaign members, click Standard Objects. To import custom objects, click Custom Objects.
    b)Specify whether you want to add new records to Salesforce, update existing records, or add and update records simultaneously.
    c)Specify matching and other criteria as necessary. Hover over the question marks for more information about each option.
    d)Specify the file that contains your data. You can specify your data file by dragging the CSV to the upload area of the page or by clicking the CSV category you’re using and then navigating to and selecting the file.
    e)Choose a character encoding method for your file. Most users can accept the default character encoding.
    f)Click Next. 
    
3.  Map your data fields to Salesforce data fields. The Data Import Wizard tries to map as many of your data fields as possible to standard Salesforce data fields. If Salesforce can’t automatically map fields, however, you do it manually. Unmapped fields are not imported into Salesforce. To see a list of standard Salesforce data fields, from Setup, at the top of the page, click Object Manager. Click the object whose fields you’re interested in, and click Fields & Relationships. For example, if you want to see a list of standard Salesforce fields for leads, click Object Manager | Lead | Fields & Relationships.
Scan the list of mapped data fields and locate any unmapped fields.
    Click Map to the left of each unmapped field.
In the Map Your Field dialog box, choose the Salesforce fields you want to map to and click Map. The Map Your Field dialog box also gives you the option of saving data from unmapped fields in a general notes field for accounts and contacts. To do so, choose Account Note or Contact Note from the Map To drop-down list and click Map.
To change mappings that Salesforce performed automatically, click Change to the left of the appropriate field, then choose the Salesforce fields you want to map to and click Map.
Click Next.
Review and start your import.
```
## Exporting Data
Getting Data from Salesforce

There are mostly two methods:
### Data Export Service
It is a inbrowser service it can used to Setup Menu

It allows you to export data manually once every 7 days (for weekly export) or 29 days (for monthly export).You can also export data automatically at weekly or monthly intervals.

### Data Loader
It is a client application that needs to be installed seperately It can be used either through user interface or command line

It is mostly used to automate the export process,or use API to integrate with another system.
