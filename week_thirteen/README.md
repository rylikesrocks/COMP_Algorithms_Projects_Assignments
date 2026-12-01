# COMP 2247-72 — Algorithms and Data Structures — Fall 2026
## Week 13 Starter Code — Binary Search Trees & AVL Trees

Two weekly assignments this week, both due **Dec 6** (25 pts each):

| Assignment | Starter file | What you write |
|---|---|---|
| Exercise 25.1 — BSTWithHeight | `Exercise25_01_YourLastName.java` | A class that **extends `BST`** and adds a recursive `height()` method |
| Exercise 26.1 — Build and Traverse an AVL Tree | `Exercise26_01_YourLastName.java` | A `main` that inserts values into an `AVLTree` and prints traversals, a search path, and the node count |

### Files in this folder

| File | Edit it? | What it is |
|---|---|---|
| `Tree.java` | No | The interface every tree implements |
| `AbstractTree.java` | No | Default traversal bodies and `isEmpty()` |
| `BST.java` | No | A complete binary search tree (insert, search, delete, traversals, `path`, iterator). You **extend** it |
| `AVLTree.java` | No | A complete AVL tree that extends `BST` and rebalances for you. You **use** it |
| `Exercise25_01_YourLastName.java` | **Yes** | Starter for Exercise 25.1 |
| `Exercise26_01_YourLastName.java` | **Yes** | Starter for Exercise 26.1 |

### How to start

1. Put all of these files in one folder. They use the default package.
2. **Rename** each exercise file *and* its class to use your last name, e.g.
   `Exercise25_01_Smith.java` containing `public class Exercise25_01_Smith`.
   The class name and file name must match exactly, including capitalization.
3. Work through the `TODO` comments in order. The starter compiles and runs
   as given; the output is wrong or empty until the TODOs are done. Each
   printed line shows the value you should get in `(expected ...)`.

### How to compile and run

From a terminal in the folder:

```
javac *.java
java Exercise25_01_Smith
java Exercise26_01_Smith
```

### Submitting

Submit **only** your two renamed exercise files to the D2L dropboxes. Your
instructor already has `BST.java`, `AVLTree.java`, `Tree.java` and
`AbstractTree.java`, so do not rename or change them — your code has to work
with them exactly as provided.

### Notes

- **Exercise 25.1:** `height()` must be computed **recursively from the root
  every time it is called**. Do not store a height in the nodes and do not
  update a counter inside `insert()`. An empty tree has height **-1** and a
  single node has height **0**.
- **Exercise 26.1:** this week you only *use* `AVLTree`. Its `insert()` already
  does the rotations; the rebalancing logic is the subject of Week 14. Read
  `AVLTree.java` anyway to see how LL, RR, LR and RL rotations look in code.
- The traversal methods (`inorder`, `preorder`, `postorder`) **print** each
  element followed by a space and return nothing. Print your label first with
  `System.out.print(...)`, call the traversal, then finish the line with
  `System.out.println()`.
- `tree.path(x)` returns an `ArrayList` of `BST.TreeNode` objects from the
  root down to `x`. Read a node's value with `node.element`.
