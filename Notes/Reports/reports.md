# Reports
Report is a list of record related to objects that meet the criteria defined.

One can filter,group and do maths on report

It can represented graphically through charts.

Eveery report is stored in a folder 
it can manage who access reports to View,Edit or Manage
It can be public,Hidden or shared

## Report Builder
Here you can create a report
#### How to Use it?
1. You need to select a report type(report type acts as a template that defines which objects and fields are available for use in a report).
2. Select fields to display in report.
3. Apply Filters
4. Group reports based on rows and columns
5. Run reports
6. Save reports
## Filters in Report
#### Stanadard Filter
It is enabled by default.
It gives you two option like which record you want to include in the report and which range of record you want to see.
Show Me and Created Date

#### Field Filter
These filters than used to refine a report based on values of a specific field.

#### Filter Logic
This allows you to combine multiple field filters with AND/OR logic to create more complex filtering criteria. 

#### Cross Filter
Basically when we use cross filter we apply on two or more objects.

Filter a report by child object using With or Without 

They allow you to include or exclude records based on related objects and their fields.

## Report Formats
There are mainly 4 types:
#### Tabular
These are the simplest report type, similar to a spreadsheet, displaying data in rows and columns without any grouping or calculations.

We can add a chart

They are best used for displaying a list of records and are suitable for exporting data. 

#### Summary Reports
Summary reports allow you to group data by columns and rows, enabling you to see subtotals and other calculations.

We can Add a chart here

Group Rows option in report builder is used in this format of report 

This type is commonly used for showing data grouped by categories, such as opportunities by account or leads by source. 

#### Matrix
Matrix reports are more complex than summary reports, allowing you to group data both by rows and columns, providing a more detailed view of the data.

They are useful for analyzing data across multiple dimensions, such as opportunities by account and month. 

#### Joined Reports
Joined reports allow you to combine data from multiple report types into a single report, providing different views of the data

B/w 2 objects there should be a relationship 

This is useful for creating comprehensive reports that include data from various related objects. 

## Report Folders
As Every report is stored in a folder so:
1. Report folder how one can access reports to View,Edit, or Manage.If you want to share multiple report then you can do it by geting all the reports into a single folder and sharing that folder.
2. They can be public,hidden or shared
3. We can control access of contents of the folder based on roles,Permissions,public groups,territories,and licencse types.

## Report Type
Report type acts as a template that defines which objects and fields are available for use in a report

There can be a MAXIMUM of 4 objects in Record Type.

It is based on relation b/w a primary object and its related object.
eg: With account with contact report type, Account is primary object and contact as realted object.

Reports display those record that meet the criteria defined in report types.

##### While creating a report we will be 2 options:
1. Primary object with related object.
2. Primary object with or without related object.
![alt text](image.png)

## Scoping Rule for Filter by Scope
They are found under setup of a object at MAX there can be 2 Scoping rules on an object.

Salesforce Scoping Rules allow you to control the records users see by default in list views, reports, and SOQL queries based on specific criteria

# Bucket Fields
I want a bucket that goona catogrize the field that they are closed won/closed lost so they will be grouped together

## Add Row Level Formula
a feature that allows you to perform calculations on individual records within a report, providing tailored insights without needing to create custom formula fields on the object.


# Reports on Duplicate Record
