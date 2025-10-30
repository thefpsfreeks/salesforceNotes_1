# What is Lightning
An app is a collection of items that work together to serve a particular function. In Lightning Experience, Lightning apps give your users access to sets of objects, tabs, and other items all in one convenient bundle in the navigation bar.
### So what things can you put in a Lightning app?
```
Most standard objects, including Home, the main Chatter feed, Groups, and People
Your org’s custom objects
Visualforce tabs
Lightning component tabs
Canvas apps via Visualforce tabs
Web tabs
```
## Creating a Lightning App
From the Home tab in Setup, enter App in the Quick Find box, then select App Manager.
Click New Lightning App. Walk through the Lightning App Wizard, creating an app with these parameters.
App Name: Energy Consultations
Description: Track energy audits and product recommendations.
Image: Your choice! Use a JPG, PNG, BMP, or GIF image that’s smaller than 5 MB. For best results, upload an image that’s 128 by 128 pixels. Images larger than the maximum display of 128 by 128 pixels are automatically resized.
Primary Hex Color Value: #FA8B05
Org Theme Options: Select the checkbox.
App Options and Utility Items: Leave as is.
Navigation Items: Add these items in this order: Home, Chatter, Groups, Energy Audits, Accounts, Contacts, Products, Tasks
Assigned to user profile: System Administrator. Maria would assign it to her consultants’ user profile, but for our purposes, it’s easier to test if we set it to System Administrator.
Click Save and Finish to exit the wizard.
From the App Launcher App Launcher icon, find and select Energy Consultations. 

## Create and Customize List Views
```
From the App Launcher, find and select the Sales app and select the Accounts tab.
From the list view controls List View Controls, select New.
Name the list Channel Customers.
Select All users can see this list view.
Click Save.
---------------------------------------ADDING FILTERS--------------------------------------------------------------------------
Click Add Filter.
From the Field dropdown menu, select Type.
Select the equals operator.
For Value, select Customer - Channel, then click Done and Save.
Add another filter where Billing State/Province equals WA,OR,CA.
```
### Customize a List View (Get Diff Info in List View)
```
From the list view controls List View Controls, select Select Fields to Display.
Move Account Site, Account Owner Alias, and Phone out of the Visible Fields area, and add Industry and Customer Priority instead. 
Click Save.
```

### Creating a List View Chart
```
From the Sales app, click the Opportunities tab.
Use the dropdown menu () to select the All Opportunities list view.
Click list view charts icon.
In the Charts panel that appears, click list view charts gear icon and select New Chart.
Name the chart Pipeline Total Valueand give it these parameters.
Chart Type: Donut Chart
Aggregate Type: Sum
Aggregate Field: Amount
Grouping Field: Account Name
The aggregate type specifies how the field data is calculated: by sum, count, or average. The aggregate field specifies the type of data to calculate. The grouping field labels the chart segments.
Click Save.
```

## Customize Record Highlights with Compact Layouts
Compact layouts control which fields your users see in the highlights panel at the top of a record.

Compact layouts help make your team more productive by presenting them with the key record information so they can easily manage their work.
### Create a Compact Layout
```
First, find and open the compact layouts node in Setup for Energy Audit.
    From Setup, click Object Manager.
    Click Energy Audit to open the object and then click Compact Layouts.
You can see that the System Default compact layout is assigned as the primary compact layout right now. We’re going to change that.
Click New.
Give the compact layout a label: Energy Audit Compact Layout.
Add these fields to the compact layout, in this order:
    Energy Audit Name
    Account
    Annual Energy Usage (kWh)
    Average Annual Electric Cost
    Type of Installation
Click Save.
Now let’s set the compact layout that you created as the primary compact layout for the object. This step makes the compact layout the new default for the Energy Audit custom object.
Click Compact Layout Assignment and then Edit Assignment.
Select Energy Audit Compact Layout and click Save.
