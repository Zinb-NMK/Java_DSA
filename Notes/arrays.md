# 📘 Arrays in Java — Short Notes

## 🔹 What is an Array?

* Collection of same data type elements
* Stored in contiguous memory
* Fixed size (cannot grow)

---

## 🔹 Declaration & Initialization

```java
int[] arr = new int[5];        // declaration + allocation
int[] arr2 = {1, 2, 3, 4};     // direct initialization
```

---

## 🔹 Indexing

* Starts from 0
* Last index = n - 1

---

## 🔹 Default Values

* int → 0
* boolean → false
* String → null

---

## 🔹 Time Complexity

* Access → O(1)
* Search → O(n)
* Insert (end) → O(1)
* Insert/Delete (middle) → O(n)

---

## 🔹 Traversal

```java
for(int i = 0; i < arr.length; i++) {
    System.out.print(arr[i] + " ");
}
```

Enhanced loop:

```java
for(int num : arr) {
    System.out.print(num + " ");
}
```

---

## 🔹 Important Concepts

* Length → arr.length
* Arrays are objects (stored in heap)
* Passed by reference

---

## 🔹 Important Patterns

* Two Pointer
* Sliding Window
* Prefix Sum
* Kadane’s Algorithm
* Binary Search

---

## 🔹 Must-Know Problems

* Two Sum
* Maximum Subarray (Kadane’s)
* Move Zeroes
* Best Time to Buy/Sell Stock
* Find Duplicate
* Rotate Array

---

## 🔹 Limitations

* Fixed size
* Costly insertion/deletion

👉 Use ArrayList for dynamic size

---

## 🔹 Interview Tips

* Check index bounds
* Handle empty array
* Dry run examples
* Focus on patterns over brute force

---

## 🔹 Quick Revision Line

Two Sum → HashMap → O(n)
