AI-Based Code Bug Detector (Java mini project)

FILES
- Main.java: detector program
- Test.java: sample source file with detectable issues

REQUIREMENTS
- Java JDK 11 or newer (Path.of and Files.readString are used)
- VS Code with Java support, or terminal/command prompt

RUN IN VS CODE / TERMINAL
1. Extract the ZIP.
2. Open the AI_Based_Code_Bug_Detector folder in VS Code.
3. Open Terminal > New Terminal.
4. Compile:
   javac Main.java
5. Run built-in sample:
   java Main
6. Analyze Test.java:
   java Main Test.java

DETECTIONS (simple rule-based checks)
- Potential == comparison (especially Java string comparisons)
- Empty catch block
- TODO comments
- Division by literal zero

IMPORTANT
This is a beginner-friendly static-analysis demo using rules and regex. It is not a
trained machine-learning model. The suggested fixes are general guidance and should
be reviewed by a developer.
