# Process Writeup
## Name: Alberto Gonzalez Jr
## Course: APCSA
## Period: 1
## Concept: Arrays

### Context
So far in APCSA, I have learned how to create **Arrays** and how to traverse them using ``for`` and enhanced ``for-each`` loops to access, delete and modify elements inside of an array. I also learned how to work with arrays of ``String s`` by apply custom made string methods to individual elements and how to apply them to standard arrays. Which I used to find the average, maximum, minimum, as well as the longest and shortest words in an array.  

When starting this unit, I already had some difficultly understanding not what arrays are, but how I could use ``for`` loops to navigate and alter an array. However, as I went through the <a href="https://courses.projectstem.org/">ProjectSTEM</a> courses, it became a little more clearer to understand.

* Enhanced loop/for-each loop - Easier form of a loop that traverses through the entire array of elements. Only goes forward and cannot be used alter an array or allow us to access the index of the element it is currently accessing,

```js 
for (double n : arr)
{
 System.out.println(n + " ");
}
```

### Insertion and Deletion
Insertion as it sounds like, involves inserting a new value into an array at a certain position. Values that are from that position are pushed to the right. Due to the length of the array, the very last item is deleted because it has no place to be stored. When I had to recreate this in a ProjectSTEM coding activity, I was confused as to how I was meant to shift the elements in an any direction. Then after looking back and taking the example code shown step by step, I noticed that to shift the values, you would have to have the original ``nums[i]`` increment equal to what it was previously. Its pretty much like setting aside room in a box so that something bigger can fit inside of it.  

```js
public static void insert(int[] nums, int val, int pos)
{
 for (int i = nums.length - 1; i > pos; i--)
 {
   nums[i] = nums[i - 1]; // shifts all values from pos to the right
 }
 nums[pos] = val;
}
int[] arr = {2, 3, 7, 11, 4, 8};
insert(arr, 9, 3);
// returns {2, 3, 7, 9, 11, 4}

```

Deletion is similar to Insertion, involves shifting the other elements to delete an singular element from a certain position. Instead of shifting the elements to the right, the strings/values in front of the deleted value would be shifted to the left. Using the same logic I used for Insertion, I was able to have a better understanding of Deletion and how to have ``nums[i]`` equal to ``nums[i+1]`` instead of ``nums[i-1]``. 


```js 
public static void delete(int[] nums, int pos)
{
 for (int i = pos; i < nums.length - 1; i++)
 {
nums[i] = nums[i + 1];
 }
}
int[] arr = {7, 4, 8, 10, 1};
delete(arr, 2);
// returns  {7, 4, 10, 1, 1}

```


### Main Challenge and Solution
One of the ProjectSTEM lessons that I had learned the most from this unit was Assignment 6, where I had to find statistics on an array of Student objects. The issue that I had involved calculating the average GPA and getting the longest name of a student. For the averageGPA, I originally thought that I had to add with the specific value as it increases throughout the loop. In reality, this would cause an error that would cause the GPA in the students array to be undefined.

```js
   public double averageGpa() 
   {
     double totalGpa = 0;
     for(Student stu : students) {
     totalGpa += stu[i];
       
     }
     return totalGpa / students.length(); 
   }
```
Due to this, I had asked help from my friend William, and he mentioned that I was supposed to use the ``getGPA()`` method so that the program can recognize what I was trying to implemen. He also said that I shouldn't use ``.length()`` with the parathesis because outside of a ``for`` loop, it does not count as a method but rather as a call to the actual length of the array. 

##### Solution for averageGPA
```js
   public double averageGpa() 
   {
     double totalGpa = 0;
     for(Student stu : students) {
       totalGpa += stu.getGpa();
       
     }
     return totalGpa / students.length; 
   }
```
For the longest name class, I originally thought that I had to use a ``for`` loop inside of a ``for`` loop to compare the individual letters of each individual string so that the program can figure out on its own which string in the entire array has the most amount of letters. However, I as made the ``for`` loops, I got stuck on what to put next. 
```js
for(int i = 0; i < students.length; i++) {
for(int j = i; j < students[i]; j++)
{ 
// ??
 }
}
Again, when I William help me to deciever what was wrong, he asked me what the purpose of the class was. Which I responded finding the longest name, to which he replied that if that was the task, why do I need the normal variation of a for loop. Due to this, I remembered about the enchanced loops and decided to use that instead. When doing the ``if`` statements, William guided me through it, mentioning the difference between ``i`` and ``students[i].getGpa`` was that ``i`` was the position and ``students[i].getGpa`` was the actual element in the array. 

##### Solution for longestName
```js
      public String getLongestName() 
   {
     String nameOfStu = "";
     int longestLength = 0;
     for(Student i : students) {
       if(i.getName().length() > longestLength) {
         longestLength = i.getName().length();
         nameOfStu = i.getName();
        }
       }
       return nameOfStu;
   }

```


### Takeaways
* **Practice Makes Perfect** - At first, getting a 10 out of 20 on the exam was a little daunting espically since I was not doing so well in other APCSA exams. Bring my average in the class lower than last marking period's. This I felt was due to me not taking the time to really practice learning how to manipulate arrays on my own instead of just doing what I thought was right. Due to this, I realized that only using the coding activites as practice has shown to not be enough for me to understand this unit.

* **Always Double Check Your Code** - Having William help me double check my code and see what was wrong really helped me to understand what I was missing. As well as having someone that I could express my thought process to when doing code. This way, I can learn the best possible solution and develop new methods on how to solve real world and coding problems.

* **for enchanced loops** - At first, I thought that ``for-each/enchanted loops`` didn't mean much considering its simplicity and it only being able to go forward. However, as William reminded me that the purpose of it was to only find the longest name inside of an array, I realized that I was mistaken and that these forms of loops are much simpler but also as useful as the normal ``for`` loops. 



