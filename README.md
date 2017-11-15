# Topological sort in Java

A topological order places each prerequisite before every course that depends on it. Supply a nonnegative course count and pairs of the form `[course, prerequisite]`, with both IDs between zero and the course count minus one. For example, `[3, 1]` creates the directed edge 1 → 3.

## Kahn’s algorithm

1. Count the incoming edges for each course and build a list of its dependents.
2. Put every course with zero incoming edges into a queue, including isolated courses.
3. Remove a ready course, append it to the order, and decrement the remaining prerequisite count for each dependent. Enqueue a dependent when its count reaches zero.

In the example, finishing course 0 makes courses 1 and 2 ready. Course 3 becomes ready only after both finish. Either order of courses 1 and 2 is valid.

If the queue empties early, each remaining course has an incoming edge from another remaining course. Following those edges backward must revisit a course, proving a directed cycle exists. The method then returns an empty Optional. Zero courses instead produce a present Optional containing an empty list.

## Big O complexity

For V courses and E prerequisite pairs, time is **O(V + E)**. Each course enters the queue at most once, and each adjacency entry is processed at most once. Auxiliary space is **O(V + E)** for the graph, incoming-edge counts, and queue. A successful result uses **O(V)** output space.

## Run

```sh
javac TopologicalSort.java
java TopologicalSort
```

Expected output for the example order and the cyclic schedule's feasibility

```text
[0, 1, 2, 3]
false
```
