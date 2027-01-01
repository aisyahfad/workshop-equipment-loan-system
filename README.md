# Workshop Equipment Loan System

**Course:** SKJ2023 - Data Structures
**Project:** T20 Workshop Equipment Loan System

A console program in Java for managing workshop equipment. Users can add, search, borrow, and return equipment, join a waiting queue and undo transactions.

## How to run

Open a terminal in the project folder

```
javac Equipment.java Main.java
java Main

```

## Menu

Option  | Action 
| :--- | :--- |
1       | Display equipment by ategory and type
2       | Add equipment
3       | Search equipment by asset tag
4       | Borrow equipment (or join the queue)
5       | Return equipment
6       | View the waiting queue for an item
7       | Undo the last transaction
8       | View Transaction History
9       | Save and exit  

## Classes

**1. Main (Main.java)**
Runs the menu and connects all the data structures.
    - Loads equipment.txt at startup.
    - Saves after adding, borrowing, returning undoing, and on exit.
    - Text fields cannot be empty or contain , or |.
    - Phone numbers must be 10 or 11 digits.
    - Borrowing an item that is on loan adds the borrower to its queue.
    - Returning an item with a queue lends it to the next person

**2. Equipment (equipment.java)**
Author: Fatin Nuralya (1250273)

Represents one piece of equipment: asset tag, name, category, type, and status (Available or On Loan)

Method          | Purpose
| :--- | :--- |
Getters         | Return the equipment details
setStatus()     | Updates the status
toFileFormat()  | Returns a comma-separated line for the file
to String()     | Returns a readable description

**3. Tree (Tree.java)**
Author: Nur Izyan Batrisyia (1253542)

| Method                  | Purpose                                               | Time |
| :--- | :--- | :--- |
| insert()                | Adds an item, creating its category or type if needed | O(n) |
| searchByAssetTag()      | Finds an item                                         | O(n) |
| deleteByAssetTAg()     | removes an item and any empty category or type        | O(n) |
| updateStatus()          | Changes an item's status                              | O(n) |
| traversePreOrder()      | Display the hierarchy                                 | O(n) |
| getTraversalOrderTags() | Lists tags in saving order                            | O(n) |

**4. Search (EquipmentSearchtree.java)**
Author: Nur Izzati (1250813)

Uses a TreeMap (red-Black Tree) keyed by asset tag for fast lookup. Tags are not case-sensitive.

Method              | Purpose                                   | Time
| :--- | :--- | :--- |
insert()            | Adds an item, rejecting duplicate tags    | O(log n)
searchByAssetTag()  | Finds an item                             | O(log n)
remove()            | Deletes an item                           | O(log n)
contains()          | Checks whether a tag exists               | O(log n)
size()              | Returns the number of items               | O(1)

**5. Queue (LoanQueue.java)**
Author: Hasya Qistina (1250300)

Keeps a first-in, first-out waiting list for each item, using a HAshMAp of ArrayDequeue.

Method                          | Purpose
| :--- | :--- |
enqueue()                       | Adds a request to the back
dequeue()                       | Removes the first request
peek()                          | Views the first request
isEmpty(), size()               | Check the queue
displayQueue()                  | Lists waiting requests, O(n)
processNextEligibleRequest()    | Serves the next person if the item is available
removeLast(), addFirst()        | Support undo

Appart of displayQueue(), these operations takeO(1) average time.


**6. Stack (TransactionStack.java)**
Author: Aisyah Mohd Fadhlan (1250125)

Records transaction in a Stack (last-in, first-out) so the latest one can be undone.

Method              | Purpose                               | Time
| :--- | :--- | :--- |
push()	            | Records a transaction	                | O(1) amortized
pop()	            | Removes the latest transaction	    | O(1)
peek()	            | Views the latest transaction	        | O(1)
isEmpty(), size()   | Check the history	                    | O(1)
displayHistory()	| Shows all transactions, newest first	| O(n)

Undo handles ADD, BORROW, QUEUE and RETURN.

## File Format

Each line of a equipment.txt has five comma-separated fields:
    assetTag,name,category,type,status

Example:
    EQ001,Cordless Drill,Power tools,Dril,Available

Lines without exactly five fields are skipped, and are lost at the next save.
## Limitations

- Waiting queues and transaction history are kept in memory only, so they are lost when the program closesx.
- Borrower details are not saved in equipment.txt.

## Team Members

| Name                  | Matric No.    | Part 
| :--- | :--- | :--- |
| Fatin Nuralya         | 1250273       | Equipment
| Nur Izyan Batrisyia   | 1253542       | Tree 
| Nur Izzati            | 1250813       | Search tree 
| Hasya Qistina         | 1250300       | Loan Queue 
| Aisyah Fadhlan        | 1250125       | Transaction Stack 

