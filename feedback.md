## Auto-generated Report for exercises-ex1-zhan-ruiang

Your submitted code passed our test cases. 👍

### Output from Style Checker (checkstyle)

Your code has violated some style guidelines. Please adhere to the CS2030S coding style.
```
Starting audit...
[WARN] /home/r/ruiang/CS2030S/exercises-ex1-zhan-ruiang/./Bank.java:8:33: Parameter name 'count_Id' must match pattern '^[a-z]([a-zA-Z0-9]*)?$'. [ParameterName]
[WARN] /home/r/ruiang/CS2030S/exercises-ex1-zhan-ruiang/./Service_begin.java:1:14: Type name 'Service_begin' must match pattern '^[A-Z][a-zA-Z0-9]*$'. [TypeName]
[WARN] /home/r/ruiang/CS2030S/exercises-ex1-zhan-ruiang/./Service_begin.java:3:15: Member name 'count_Id' must match pattern '^[a-z][a-zA-Z0-9]*$'. [MemberName]
[WARN] /home/r/ruiang/CS2030S/exercises-ex1-zhan-ruiang/./Service_end.java:1:14: Type name 'Service_end' must match pattern '^[A-Z][a-zA-Z0-9]*$'. [TypeName]
Audit done.
```

### Output from Static Code Analyzer (pmd)

Our static code analyzer uncovers the following issues (may repeat what our bot discovered):
```
./Arrival.java:16:	SimplifyBooleanExpressions:	Avoid unnecessary comparisons in boolean expressions
./Depature.java:8:	UnusedAssignment:	The initializer for variable 'str' is never used (overwritten on line 10)
./Service_begin.java:3:	UnusedPrivateField:	Avoid unused private fields such as 'count_Id'.
```

### Summary

Please refer to the errors and warnings above and improve your work.  Note that there could be other issues that are not detectable by the tools we used.  The tutors will look at your code and make additional comments and suggestions to improve.

### Achievement Badge

Good (Has Design Flaws, Warnings, and/or Style Errors)
