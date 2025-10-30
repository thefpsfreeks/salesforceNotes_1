# Screen Flow
It Guides User through a business process 

We can create some UI using Screen flow and can be intractable 

IT is the only flow that can interact with a user other flows runs in the background only 

It can be launched through:
    Lightning Page(3 Types: App,Record and Home)
    Experience Cloud Site(It is cloud where we build sites)
    Quick Actions(We cna create Actions as Global or Object Specific Actions)
    and more(Such as we can place it using lightning web compliment)

## Scenario 1
1. Create a Screen Flow to Create an Opportunity related to an Account.
For Creating a oppotunity record from user we will require the data of all the required fields from the user.

2. Debug the Flow.
3. Launch Screen Flow through Quick Action and Test 
4. Handle Flow Errors.
5. Place Screen Flow on Account Record Page and Test.

Lookup relationship in a flow are linked by using ID.

## Scenario 2
1. Create a Contact by placing Screen Flow on Home Page of 'Sanjay Gupta Tech School' App.
2. Option to attach a File and File should be related to Contact.
3. Option to link Contact with an Account [Lookup in Flow]
4. Upon Contact creation send an email.
5. Try to place the flow on App Page and Test.

## When a fLow Fails?
When a flow fails we can set up a flow exception email that will send a email

## Paused and failed flow interviews
#### Failed Interview
it is found under setup it tells us where and which flow failled when we click on it

#### Pause Interview
It tells which flows are paused we have to go to automation settting and check the checkbox that says allow users to pause flows.

We can pause and unpause flow from there.


## Use of loops
In salesforce you cant perform DML operations directly inside a loop. So for it we have governor limit there is a limit of 150 dml statements in a single transaction.
So for adding more than 150 records what we can do is store them in list and add that record into a list this called as bulk

## Use of sub flow
a Subflow is a powerful way to reuse logic and modularize your flows. It lets you call another flow (called a subflow) from within a flow (called the main flow or parent flow).



![alt text](image-4.png)

### Post to Chatter Action through Flow
![alt text](image-5.png)

### FFF
1. Account me Ammount hai and it should have the sum of all the ammount on the cases on it.
2. Show the number of contacts associated with a single account on a field called as contact number on account record page.