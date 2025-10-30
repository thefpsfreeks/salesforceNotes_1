# Database is Sales Force
In Salesforce Object is a database table,collumns as fields and rows as records.
## Types of Object (I KNOW THAT SO SKIP)
Standrd Object: Tables that are already included in Salesforce like Account, Contact, Lead, and Opportunity

Custom OBject: Tables that are made by the developer 
### Creating a custom Object
```
Scroll to the bottom of this page and create a trailhead playground. Don’t skip this step! You need to use a fresh and clean Trailhead Playground for this module.
Note: Even if you're completing this module as part of the Admin Beginner trail, be sure and create a new Trailhead Playground to complete these steps. You don't need to reinstall the Dreamhouse app in the new playground org.
Once your playground is created (it takes a minute!), press Launch.
Click the gear icon The setup gear. at the top of the page and launch setup.
Click the Object Manager tab.
Click Create | Custom Object in the top-right corner.
For Label, enter Property. Notice that the Object Name and Record Name fields auto-fill.
For Plural Label, enter Properties.
Prior to saving the custom object, scroll to the bottom of the page and select the checkbox Launch New Custom Tab Wizard after saving this custom object.
Leave the rest of the values as default and click Save.
On the New Custom Object Tab page, click the Tab Style field and select a style you like. The style sets the icon to display in the UI for the object.
Click Next, Next, and Save.
```
### Create a Custom Field
```
From Setup, go to Object Manager | Property.
In the sidebar, click Fields & Relationships. Notice that there are already some fields there. There’s a name field and some of the system fields you learned about earlier.
Click New in the top right.
For data type, select Currency.
Click Next.
Fill out the following:
Field Label: Price
Description: The listed sale price of the home.
Check the Required box.
Click Next, Next again, and then Save.
```

### Create a Record
```
From the App Launcher (The App Launcher icon. in the navigation bar), find and select Sales.
Click the Properties tab in the navigation bar. If you don’t see it, look under the More dropdown.
Click New in the top corner.
Enter a name and price for the property and click Save.
```

# Relation ship in Objects
There are mainly 5 type of relationship that are:
```
1. Master-Detail Relationship
2. Lookup Relationship
3. Many-to-Many Relationship
4. Self-Relationship
5. Hierarchical Relationship
```
## 1.Master-Detail Relationship
It is a strong parrent-chil relationship where child(detail) is STRICTLY LINKED with parrent(master)

We can only have 2 M-D Relationship on a custom object

Master controls the behaviour of detail such as security and sharing

When Master is Deleated all the child associated with it will also delete

## 2. Lookup Relationship
USed when we need loosely coupled relationship
It is can be one-one or one-many
It is mainly used to signify Parrent object and a child object


## 3. Many-to-Many Relationship
Here we use a Junction Object(It is a custom object used to create Many to Many Relationship)

if one student is realted to multiple classes then we will create a junction object and in that junction object we will have master detail to student and master detail to class

This relationship type allows connecting multiple records of one object to multiple records of another object.

## 4. Hierarchical Relationship
It is a special type of lookup that is used only on user object

Each user record can have a lookup to anotther user record as a manager

It is just like lookup but it is used for user object.


# Schema Builder
It is basically used to explain and visualize all the attributes(properies) of an object

## Creating a CUSTOM OBJECT USING A SCHEMA BUILDER
```
In the left sidebar, click the Elements tab.
Click Object and drag it onto the canvas.
Enter information about your object. You can make it whatever you want!
Click Save. 
```
## Adding Field on an Object USING SCHEMA BUILDER
```
Go to Element
Then Select any Datatype
Drag and drop that Data Type on the object you wanna use
Thats it
```
## Converting Lookup to Master Detail
Add all the values in the lookup field then simply change the datatype to Master Detail

## Converting Master-Detail Relationship to Lookup Relationship
First delte all the rollup summary(if made on the parrent object and even from recycle bin) then populate all the value in the field thne simply change the datatype

# LookupFilter
Restricts the records that are available to be selected in a lookup field
for eg: We have record type Fresher then we will make a lookup filter such that only some things of the lookup relationship is available to the user
if we have record type accountant then only account details of students is available to accountant
