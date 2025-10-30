# Collection Method in Apex

## List Methods
List are ordered collection that can contain duplicate
``` Java
1. add(value) (Add single element)
    mtList.add('Apple');

2. add(idex,value)  (Add single element at a particular element)
    myList.add(1,'Bamama');

3. addAll(fromList) (Add all elements from another list )
    myList.addAll(otherList);
    myList1.addAll(myList2);

4. clear()  (Remove all elements from list)
    myList.clear();

5. clone() (Returns a copy of the list)
    List<String> copy = mylist.clone();

6. contains(value) (Check if value exists)
    myList.contains('Apple'); // Returns Either true or false value

7. equals(list2) (Compare two lists)
    myList.equals(otherList); // Returns true if it is equal

8. get(index)   (Get element by position)
    String first = myList.get(0);

9. isEmpty()    (Return true if the the List is empty)
    String check = myList.isEmpty();

10. remove(index)   (Remove a element at a partucular index)
    myList.remove(2);

11. set(index,value)  (Used to replace a index at a particular index)
    myList.set(1,'BMW');

12. size()  (Used to return the size of a List)
    Integer count= myList.size();

13. sort()   (Used to sort the list in ascending order)
    myList.sort();

/// WRONG WE do not have a built function to reverse a list in Apex
14. reverse() (Used to sort the list in descending order)
    myList.reverse();

``` 
## Set Methods
Set are unordered collection without duplicates
``` Java
1. add(value)  (USED to add a single element)
    mySet.add('Apple');

2. addAll(fromSet/List) (Adll all elements from another collection) 
    mySet.addAll(my.List);

3. clear() (Remove all elements from set)
    mySet.clear();

4. clone() (Makes a copy)
    Set<String> copy = mySet.clone();

5. contains(value) (Check if a value exists)
    mySet.contains('Apple'); // Returns true if it is there

6. equals(set2) (Returns true if it is equal to the other set)
    Boolean check = mySet.equals(set2);   // gives true or false

7. isEmpty()   (Check if the set is empty or not)
    mySet.isEmpty();

8. remove(value) (Used to remove a particular value from the set)
    mySet.remove('Apple');

9. size()   (Used to get the size of a set it starts from 1)
    mySet.size();

```

## Map Methods
Map stores key-value pairs
``` Java
1. clear() (Used to remove all entries)
    myMap.clear();

2. clone()  (Return a copy)
    Map<Integer,String> map2= map1.clone();
    Map<Id,Account> copy = myMap.clone();

3. containsKey(key) (Check if a key exists in a map or not)
    myMap.containsKey(accId);

4. equals(map2)   (Check if they are equal return true if they are)
    Boolean check = myMap.equals(myMap2);

5. get(key) (Get value by a key)
    Account acc=myMap.get(accId);

6. isEmpty()

7. keySet() (Get all keys as a Set)
    Set<Id> keys = myMap.keySet();

8. put(key,value)  (Add or ipdate entry)
    myMap.put(accId,acc);

9. putAll(map2)  (Add all entries from another map)
    myMap.putAll(otherMap);

10. remove(key)  (Remove entry by key)
    myMap.remove(accID);

11. size()   (Return the Number of entries)
    Integer count = myMap.size();

12. values()  (Get all values as a List)
    List <Account> accList = myMap.values();

```