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


### Main Challenge 
One of the ProjectSTEM lessons that I had learned the most from this unit was Assignment 6, where I had to find statistics on an array of Student objects.


### Solution 




















### Takeaways
At first, getting a 10 out of 20 on the exam was a little daunting espically since I was not doing so well in other APCSA exams. Bring my average in the class lower than last marking period's. 

### Always Have a 2nd Opinion: 

### 



