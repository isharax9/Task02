# School Timetable Scheduler

**Author:** H.M.Ishara Lakshitha Bandara  
**License:** MIT  
**Language:** Java (Standard JDK - No external libraries)

---

## Overview

This project implements a **School Timetable Scheduler** system designed to efficiently manage weekly schedules for teachers. The system enforces strict temporal constraints, ensuring that no teacher is assigned to two classes simultaneously. This is a classic **Constraint Satisfaction Problem (CSP)** implemented using optimal data structures and algorithms.

---

## Features

✓ **Conflict Detection**: Prevents double-booking of teachers (O(1) time complexity)  
✓ **Efficient Storage**: Hybrid EnumMap + Array structure for optimal performance  
✓ **Type Safety**: Enum-based time slots and days prevent invalid states  
✓ **Immutable Design**: Thread-safe payload objects  
✓ **Console Visualization**: ASCII table renderer for clear schedule display  
✓ **Custom Exceptions**: Detailed conflict reporting  

---

## Architecture

### Data Structure: Hybrid EnumMap Grid

```
Map<Day, LectureSession[]>
 └─ EnumMap<Day> (Outer Layer)
    └─ LectureSession[] (Inner Layer - Array indexed by Period)
```

**Why this approach?**

1. **EnumMap for Days**: 
   - Internally uses a compact array (not hash table)
   - O(1) access time
   - Memory efficient (only 5 slots for Mon-Fri)
   - Type-safe (prevents invalid day keys)

2. **Array for Periods**:
   - Fixed-size array indexed by Period.ordinal()
   - Direct memory addressing
   - Fastest possible access method

### Compared to Alternatives

| Data Structure | Access Time | Memory Efficiency | Flexibility | Verdict |
|----------------|-------------|-------------------|-------------|----------|
| **2D Array** | O(1) | Low (wastes space for nulls) | Very Low | Rigid but fast |
| **Linked List** | O(n) | Medium (pointer overhead) | High | Too slow for lookups |
| **HashMap** | O(1) avg | High (for sparse data) | High | Good, but we optimized further |
| **Interval Tree** | O(log n) | Medium | Very High | Overkill for fixed periods |
| **EnumMap + Array** | **O(1)** | **Optimal** | **Medium** | **✅ Selected** |

---

## Class Diagram

```
Period (Enum)
  - ONE, TWO, THREE, ..., SEVEN, LUNCH
  + getTimeRange(): String

Day (Enum)
  - MONDAY, TUESDAY, ..., FRIDAY

Subject
  - code: String
  - name: String

ClassRoom
  - roomId: String
  - capacity: int

LectureSession
  - subject: Subject
  - room: ClassRoom
  - studentGroup: String

TeacherSchedule
  - teacherName: String
  - weeklyGrid: Map<Day, LectureSession[]>
  + assignClass(Day, Period, LectureSession)
  + removeClass(Day, Period)
  + getSession(Day, Period): LectureSession

ScheduleVisualizer
  + printSchedule(TeacherSchedule)
```

---

## Performance Analysis

### Time Complexity

| Operation | Complexity | Reasoning |
|-----------|------------|----------|
| **Initialize Schedule** | O(d × p) | d=5 days, p=8 periods → O(40) ≈ O(1) |
| **Assign Class** | **O(1)** | Direct array access via enum ordinal |
| **Check Conflict** | **O(1)** | Simple null check |
| **Remove Class** | **O(1)** | Direct array access and null assignment |
| **Display Schedule** | O(d × p) | Must traverse entire grid → O(40) ≈ O(1) |

### Memory Footprint

**Our Hybrid Approach:**
- 5 days × 8 periods = 40 slots
- Reference size: 4 bytes (compressed oops)
- **Total: ~160 bytes** for structure

**Linked List Comparison:**
- 40 nodes × 24 bytes overhead = **960 bytes**
- **Our approach is 6× more memory efficient**

---

## Usage

### Compilation

```bash
cd src
javac *.java
```

### Execution

```bash
java SchoolSchedulerApp
```

### Expected Output

```
=== School Timetable Scheduler System ===
Initializing system components...

--- Initiating Schedule Operations ---

✓ Scheduled MATH101 for Mr. John Doe on MONDAY at ONE.
✓ Scheduled MATH101 for Mr. John Doe on MONDAY at TWO.
...

--- Testing Class Removal ---

⚠ Slot was already empty.
INFO: Cleared slot TWO on FRIDAY.
...

--- Attempting Conflict Injection ---

Trying to book Monday Period ONE again (should fail)...

⛔ OPERATION BLOCKED: CONFLICT: Mr. John Doe is already teaching Calculus in Room 101 at 08:00 - 09:00 on MONDAY.

--- Final Schedule Display ---

+-------------------+-------------------+-------------------+-------------------+-------------------+-------------------+
| TIMETABLE FOR MR. JOHN DOE                                                                                         |
+-------------------+-------------------+-------------------+-------------------+-------------------+-------------------+
| TIME / DAY        | MONDAY            | TUESDAY           | WEDNESDAY         | THURSDAY          | FRIDAY            |
+-------------------+-------------------+-------------------+-------------------+-------------------+-------------------+
| 08:00 - 09:00     | MATH101           | PHYS201           | ---               | MATH101           | ---               |
| 09:00 - 10:00     | MATH101           | ---               | ENG101            | ---               | CS303             |
...
```

---

## Code Quality Features

### 1. Type Safety
- Enum-based time slots prevent invalid periods
- EnumMap ensures only valid days are used
- Compile-time error checking

### 2. Immutability
- All payload objects (Subject, ClassRoom, LectureSession) use `final` fields
- Thread-safe by design
- Prevents accidental state mutations

### 3. Exception Handling
- Custom `ScheduleConflictException` for clear error messages
- Distinguishes scheduling conflicts from general errors
- Facilitates debugging

### 4. Separation of Concerns
- **Domain Model**: Period, Day, Subject, ClassRoom, LectureSession
- **Data Management**: TeacherSchedule
- **Visualization**: ScheduleVisualizer
- **Driver**: SchoolSchedulerApp

---

## Scalability & Future Extensions

### Possible Enhancements

1. **Multi-Teacher Support**: Extend to manage multiple teachers' schedules
2. **Room Conflict Detection**: Check if a room is double-booked
3. **Student Group Conflicts**: Ensure students aren't scheduled for two classes simultaneously
4. **Database Integration**: Persist schedules to SQL database
5. **Web API**: Expose via REST endpoints (Spring Boot)
6. **Soft Constraints**: Add teacher preferences (e.g., no Friday afternoon classes)
7. **Search Functionality**: "When does Mr. Doe teach MATH101?" → Requires reverse index
8. **Concurrency**: Use `synchronized` or `Collections.synchronizedMap` for multi-threaded access

---

## Testing

The `SchoolSchedulerApp` includes built-in test cases:

✅ **Successful Assignment**: Multiple classes across different days  
✅ **Conflict Detection**: Attempts to double-book a time slot  
✅ **Removal**: Deletes a class and clears the slot  
✅ **Edge Cases**: Removing from empty slot  
✅ **Visualization**: Displays full weekly schedule  

---

## Theoretical Foundation

This implementation is grounded in:

- **Graph Coloring Problem**: Each class is a node; shared resources create edges
- **Constraint Satisfaction Problem (CSP)**: Enforces teacher singularity constraint
- **Time Discretization**: Uses fixed periods instead of continuous intervals
- **Hash-Based Indexing**: EnumMap uses ordinal-based array indexing

---

## References

1. [Algorithm for creating a school timetable - Stack Overflow](https://stackoverflow.com/questions/2177836/algorithm-for-creating-a-school-timetable)
2. [How to Make a School Timetable? - Baeldung](https://www.baeldung.com/cs/school-timetable-constraint-satisfaction)
3. [Java EnumMap Documentation](https://docs.oracle.com/javase/8/docs/api/java/util/EnumMap.html)
4. [Arrays vs Linked Lists - Medium](https://medium.com/@alejandro.itoaramendia/arrays-vs-linked-lists-a-complete-guide-bc23c0ab0e7c)
5. [Mastering Enums in Java - Dev Cookies](https://devcookies.medium.com/mastering-enums-in-java-boost-your-code-quality-and-readability-29bb966c05dc)

---

## License

MIT License - Copyright (c) 2025 H.M.Ishara Lakshitha Bandara

See [LICENSE](LICENSE) file for details.

---

## Conclusion

This project demonstrates mastery of:
- Data structure selection and justification
- Algorithm complexity analysis
- Java type system (Enums, Generics)
- Object-oriented design principles
- Constraint satisfaction problem modeling

The hybrid EnumMap + Array approach achieves **O(1) time complexity** for all critical operations while maintaining **type safety** and **memory efficiency**.
