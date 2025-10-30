# Data Security
Data Security is important because you need to control what a user or group of user can see in the org or app.
Salesforce provides layered sharing model.
    There are in total 4 layers that avilable in salesforce
You can easily assign different data sets to different group of users.
You can control access to your whole org, any specific object, fields, and records.

## Levels of Data Access(WE can aply Data Security on all theese Levels)
#### Orginization
Maintains a list of Authorised USERS

You can set password policies of a org(Set password restrictions and login lookout policies of all users)

Limit Login to certain hourse and locations
    Limit IP ADDRESS from which a user can login(NETWORK ACCESS) 
    Limit the times at which users can log in
#### Object Level Secutirty
You can control object level permission for both standard and custom objects

You can set permissions for a particular object

You can give permissions to view,create,delete and edit any records on that object

You can control object permissions using profiles and permission sets
#### Field Records
You can restrict access to certain fields in Salesforce,even if user has object level access.   

You can make field visible to a particular user and hide from another users.

You can give read or edit permission to a field,if you do not give both then the field will not be visible
(Visible is used to read and edit & Read only is used for Read only)

## Profile
It is a collection setting and permissions.

A profile can be assigned to many users but a user can have only one profile at a time

Profile settings determine which data the user can see and permission determine what user can do with that data

To create a new profile you will need to clone existing profile

## What can be controlled through profiles?
Assigned App & Assigned Connected Apps
Object Settings
App Permissions
Apex Class & VF Page Access
External Data Source Access
Named Credential Access
Flow Access
Custom Permissions & Custom Metadata Type
Custom Setting Definitions
System Permissions

## Enhanced Profile User Interface
Turn it on User Management Interface

# By the year 2026 all the permissions will be shifteed to permission set only

# Profile and Permission Set(Used in Object Level Security)
Here take this example suppose there are 20 users in a profile and i want only out of those 20 only 5 users can access a record so i will create a permission set on that profile that will include those extra permission that i want to give to those 5 users.

## Permission Set
It is like power of attorney it can be used to assign temporary power.
A permission set is a collection of settings and permissions that give user access to various tools and functions.
Permission sets extend users functional access without changing their profile.
Through Permission sets permission can be granted and any time it can be taken away as well.
Users can have only one profile, but they can have multiple permission sets assigned.

## What can be controlled through Permission Set?
Assigned App & Assigned Connected Apps
Object Settings
App Permissions
Apex Class & VF Page Access
External Data Source Access
Named Credential Access
Flow Access
Custom Permissions & Custom Metadata Type
Custom Setting Definitions
System Permissions
# IMP NOTE
```
Permition rule is CHild of Profile a user will have genes of profile along with something new that cna be found in permition set.
```
# Permission Set Group
Permission set group bundles diffrent permissions together on basis of their persona(role) like on which particular group users are working in an orginization
A permission set group includes all the permissions available in the permission sets.
One permission set can be included in more than one permission set groups.
A user can be assigned one or more Permission Set Groups.
Also we can assign Permission Set and Permission Set Groups together to users.

## What is MUTE is Permission Set Group?
One can mute some permissions in Permission Set Groups so that they won't be given to the user.

If you mute particular permission in Permission Set Group then it won't impact individual Permission Set, they remain intact.

You can anytime unmute the permissions in permission set group.

## Some IMP POINTS
```
Edit will give you edit informations
Modify ALl will give you edit access to all Record even though you dont have access to those Records
i.e it will give you access to records as well
```
