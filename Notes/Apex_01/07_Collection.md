# Collection in Apex
A collection is a variable type that can hold multiple items of the same data type.
```
There are 3 types of collections that are commonly used in Apex i.e
1. Lists
2. Sets
3. Maps 
```
## Lists
A list is an ordered collection of elements that are distinguished by their indices. List elements can be of any datatype
i.e primitive types,collections, sObjects, user-defined types, and built-in Apex types.
``` Java
// Creating an empty list of String
List<String> my_list = new List<String>();
// Creating a nested list
List<List<Set<Integer>>> my_list_2= new List<List<Set<Integer>>>();
```