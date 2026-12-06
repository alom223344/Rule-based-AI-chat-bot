import java.util.*;


// Interface
interface AnswerProvider {
String getAnswer(String question);
}

// TopicInfo class: Encapsulation
class TopicInfo {
private String definition;
private String analogy;
private String exampleCode;

public TopicInfo(String definition, String analogy, String exampleCode) {
this.definition = definition;
this.analogy = analogy;
this.exampleCode = exampleCode;
}

public String getDefinition() {
return definition;
}

public String getAnalogy() {
return analogy;
}

public String getExampleCode() {
return exampleCode;
}
}

// Main chatbot class
public class chatbot implements AnswerProvider {

private Scanner sc = new Scanner(System.in);

// HashMap stores topic information
private HashMap<String, TopicInfo> answers = new HashMap<>();

// ArrayList stores topic names
private ArrayList<String> topics = new ArrayList<>();

// Vector stores chat history
private Vector<String> chatHistory = new Vector<>();

// Multithreading
// Store all question threads
private ArrayList<Thread> questionThreads = new ArrayList<>();

// Constructor
public chatbot() {
loadAllAnswers();
}

// Helper method to add topics
private void addTopic(String key, String definition,
String analogy, String exampleCode) {

answers.put(key, new TopicInfo(
definition, analogy, exampleCode
));

topics.add(key);
}

// Helper method to format example code
private String code(String... lines) {
return String.join("\n", lines);
}

// Load all 21 topics
private void loadAllAnswers() {

// 1. Class
addTopic("class",
"A class is a blueprint used to create objects.",
"A house design is a blueprint. Many houses can be built using that design.",
code(
"class Student {",
" String name;",
" void study() {",
" System.out.println(\"Student is studying\");",
" }",
"}"
)
);

// 2. Object
addTopic("object",
"An object is an instance of a class.",
"A house built using a house design is an object.",
code(
"class Student {",
" String name = \"Alom\";",
"}",
"",
"public class Main {",
" public static void main(String[] args) {",
" Student s1 = new Student();",
" System.out.println(s1.name);",
" }",
"}"
)
);

// 3. Method
addTopic("method",
"A method is a block of code that performs a specific task.",
"A calculator has different functions, such as addition and subtraction.",
code(
"class Calculator {",
" void add() {",
" int a = 10;",
" int b = 20;",
" System.out.println(a + b);",
" }",
"}"
)
);

// 4. Constructor
addTopic("constructor",
"A constructor initializes an object when it is created.",
"When you buy a new phone, its initial setup prepares it for use.",
code(
"class Student {",
" String name;",
"",
" Student(String n) {",
" name = n;",
" }",
"}",
"",
"Student s1 = new Student(\"Alom\");"
)
);

// 5. Encapsulation
addTopic("encapsulation",
"Encapsulation means wrapping data and methods together and controlling access to data.",
"An ATM protects your bank account. You use buttons instead of directly accessing its internal system.",
code(
"class BankAccount {",
" private double balance = 5000;",
"",
" public double getBalance() {",
" return balance;",
" }",
"}",
"",
"BankAccount account = new BankAccount();",
"System.out.println(account.getBalance());"
)
);

// 6. Abstraction
addTopic("abstraction",
"Abstraction hides implementation details and shows only essential features.",
"You drive a car using the steering wheel and pedals without knowing how its engine works internally.",
code(
"abstract class Animal {",
" abstract void sound();",
"}",
"",
"class Dog extends Animal {",
" void sound() {",
" System.out.println(\"Bark\");",
" }",
"}"
)
);

// 7. Polymorphism
addTopic("polymorphism",
"Polymorphism means one interface or reference can represent different forms of objects.",
"The same person can act as a student at university and a customer at a shop.",
code(
"class Animal {",
" void sound() {",
" System.out.println(\"Animal sound\");",
" }",
"}",
"",
"class Dog extends Animal {",
" void sound() {",
" System.out.println(\"Bark\");",
" }",
"}",
"",
"Animal a = new Dog();",
"a.sound();"
)
);

// 8. Interface
addTopic("interface",
"An interface defines methods that implementing classes must provide.",
"A university examination rule tells students what they must do, but each student completes the exam individually.",
code(
"interface Vehicle {",
" void start();",
"}",
"",
"class Car implements Vehicle {",
" public void start() {",
" System.out.println(\"Car starts\");",
" }",
"}"
)
);

// 9. ArrayList
addTopic("arraylist",
"ArrayList is a resizable collection used to store elements.",
"It is like a shopping list where you can add or remove items.",
code(
"import java.util.ArrayList;",
"",
"ArrayList<String> names = new ArrayList<>();",
"names.add(\"Alom\");",
"names.add(\"Rahim\");",
"names.add(\"Karim\");",
"",
"System.out.println(names);",
"System.out.println(names.get(0));"
)
);

// 10. HashMap
addTopic("hashmap",
"HashMap stores data in key-value pairs.",
"A dictionary uses a word as a key and its meaning as a value.",
code(
"import java.util.HashMap;",
"",
"HashMap<String, Integer> marks = new HashMap<>();",
"marks.put(\"Alom\", 90);",
"marks.put(\"Rahim\", 85);",
"",
"System.out.println(marks.get(\"Alom\"));"
)
);

// 11. Vector
addTopic("vector",
"Vector is a growable array that synchronizes its individual operations.",
"It is like a list where individual operations are protected when multiple people access it.",
code(
"import java.util.Vector;",
"",
"Vector<String> names = new Vector<>();",
"names.add(\"Alom\");",
"names.add(\"Rahim\");",
"",
"System.out.println(names);"
)
);

// 12. Method Overloading
addTopic("method overloading",
"Method overloading means having multiple methods with the same name but different parameter lists.",
"A restaurant can take orders by food name or by food name and quantity.",
code(
"class Calculator {",
" int add(int a, int b) {",
" return a + b;",
" }",
"",
" int add(int a, int b, int c) {",
" return a + b + c;",
" }",
"}"
)
);

// 13. Method Overriding
addTopic("method overriding",
"Method overriding happens when a child class provides its own implementation of a parent class method.",
"A child may follow a family recipe but change how a particular dish is prepared.",
code(
"class Animal {",
" void sound() {",
" System.out.println(\"Animal sound\");",
" }",
"}",
"",
"class Dog extends Animal {",
" @Override",
" void sound() {",
" System.out.println(\"Bark\");",
" }",
"}"
)
);

// 14. Multithreading
addTopic("multithreading",
"Multithreading allows multiple threads to execute tasks concurrently.",
"In a restaurant, different workers can cook, serve, and clean at the same time.",
code(
"class MyThread extends Thread {",
" public void run() {",
" System.out.println(\"Thread is running\");",
" }",
"}",
"",
"MyThread t = new MyThread();",
"t.start();"
)
);

// 15. Exception Handling
addTopic("exception",
"Exception handling manages runtime errors so the program can handle them gracefully.",
"A safety net catches a person if they fall.",
code(
"try {",
" int result = 10 / 0;",
"} catch (ArithmeticException e) {",
" System.out.println(\"Cannot divide by zero\");",
"} finally {",
" System.out.println(\"Program finished\");",
"}"
)
);

// 16. Lambda Expression
addTopic("lambda",
"A lambda expression is a short way to write an implementation of a functional interface.",
"It is like giving a short instruction instead of writing a long explanation.",
code(
"interface Message {",
" void show();",
"}",
"",
"Message m = () ->",
" System.out.println(\"Hello Java\");",
"",
"m.show();"
)
);

// 17. Inheritance
addTopic("inheritance",
"Inheritance allows one class to acquire fields and methods from another class.",
"A child can inherit characteristics from their parents.",
code(
"class Animal {",
" void eat() {",
" System.out.println(\"Eating\");",
" }",
"}",
"",
"class Dog extends Animal {",
" void bark() {",
" System.out.println(\"Barking\");",
" }",
"}",
"",
"Dog d = new Dog();",
"d.eat();",
"d.bark();"
)
);

// 18. Static
addTopic("static",
"Static members belong to the class rather than individual objects.",
"A university name is shared by all students of that university.",
code(
"class Student {",
" static String university = \"ABC University\";",
"}",
"",
"System.out.println(Student.university);"
)
);

// 19. Final
addTopic("final",
"The final keyword prevents a variable from being reassigned, a method from being overridden, or a class from being extended.",
"A permanent rule cannot be changed.",
code(
"class Example {",
" final int MAX = 100;",
"",
" final void display() {",
" System.out.println(MAX);",
" }",
"}"
)
);

// 20. join()
addTopic("join",
"The join() method makes the current thread wait until another thread finishes.",
"You wait for your friend to finish a task before starting your next task.",
code(
"class MyThread extends Thread {",
" public void run() {",
" for (int i = 1; i <= 3; i++) {",
" System.out.println(i);",
" }",
" }",
"}",
"",
"MyThread t = new MyThread();",
"t.start();",
"",
"try {",
" t.join();",
"} catch (InterruptedException e) {",
" System.out.println(e);",
"}",
"",
"System.out.println(\"Main finished\");"
)
);

// 21. sleep()
addTopic("sleep",
"Thread.sleep() pauses the currently executing thread for a specified time.",
"It is like taking a short break before continuing your work.",
code(
"class MyThread extends Thread {",
" public void run() {",
" for (int i = 1; i <= 5; i++) {",
" System.out.println(i);",
"",
" try {",
" Thread.sleep(1000);",
" } catch (InterruptedException e) {",
" System.out.println(e);",
" }",
" }",
" }",
"}",
"",
"MyThread t = new MyThread();",
"t.start();"
)
);
}

// Method Overloading
public String searchAnswer(String question) {
return searchAnswer(question, "all");
}

public String searchAnswer(String question, String mode) {

String q = normalize(question);
String matchedTopic = null;

// Find the longest matching topic
for (String topic : topics) {
String key = normalize(topic);

if (q.contains(key)) {
if (matchedTopic == null ||
key.length() > normalize(matchedTopic).length()) {
matchedTopic = topic;
}
}
}

if (matchedTopic == null) {
return "Sorry! I don't know this topic yet.\n"
+ "Try asking about one of the 21 Java topics.";
}

TopicInfo info = answers.get(matchedTopic);

StringBuilder result = new StringBuilder();

result.append("\n========== ")
.append(matchedTopic.toUpperCase())
.append(" ==========\n");

if (mode.equals("all") || mode.equals("definition")) {
result.append("\nDEFINITION:\n")
.append(info.getDefinition())
.append("\n");
}

if (mode.equals("all") || mode.equals("analogy")) {
result.append("\nREAL-LIFE ANALOGY:\n")
.append(info.getAnalogy())
.append("\n");
}

if (mode.equals("all") || mode.equals("example")) {
result.append("\nJAVA EXAMPLE CODE:\n")
.append(info.getExampleCode())
.append("\n");
}

return result.toString();
}

// Remove spaces and punctuation for easier searching
private String normalize(String text) {
return text.toLowerCase().replaceAll("[^a-z0-9]", "");
}

// Decide what the user wants
private String detectMode(String question) {

String q = question.toLowerCase();

if (q.contains("analogy") || q.contains("real life")) {
return "analogy";
}

if (q.contains("example") || q.contains("code")
|| q.contains("program")) {
return "example";
}

if (q.contains("definition") || q.contains("meaning")) {
return "definition";
}

// Default: show everything
return "all";
}

// Overriding interface method
@Override
public String getAnswer(String question) {

String mode = detectMode(question);

return searchAnswer(question, mode);
}

// Ask question using a background thread
// Ask question using Thread
private void askQuestion(String question) {

    Thread t = new Thread(() -> {

        try {
            String answer = getAnswer(question);

            System.out.println("\nCHATBOT:");
            System.out.println(answer);

            synchronized (chatHistory) {
                chatHistory.add("YOU: " + question);
                chatHistory.add("BOT: " + answer);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

    });

    questionThreads.add(t);
    t.start();
}
// Wait for all question threads
private void waitForQuestions() {

    for (Thread t : questionThreads) {

        try {
            t.join();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Thread interrupted.");
            return;
        }
    }

    questionThreads.clear();
}
// Display all available topics
private void showTopics() {

System.out.println("\n========== AVAILABLE TOPICS ==========");

for (int i = 0; i < topics.size(); i++) {
System.out.println((i + 1) + ". " + topics.get(i));
}
}

// Display conversation history
private void showHistory() {

synchronized (chatHistory) {

System.out.println("\n========== CHAT HISTORY ==========");

if (chatHistory.isEmpty()) {
System.out.println("No conversation yet.");
} else {
for (String message : chatHistory) {
System.out.println(message);
}
}
}
}

// Main chatbot menu
public void start() {

System.out.println("==================================");
System.out.println(" JAVA AI LEARNING CHATBOT");
System.out.println("==================================");

System.out.println("Hello! I can teach you 21 Java topics.");

boolean running = true;

while (running) {

System.out.println("\n----------------------------------");
System.out.println("1. Ask a Java question");
System.out.println("2. Show all topics");
System.out.println("3. Show chat history");
System.out.println("4. Exit");
System.out.print("Enter your choice: ");

String choice = sc.nextLine();

switch (choice) {

case "1":
System.out.print("\nAsk your question: ");
String question = sc.nextLine();

askQuestion(question);
break;

case "2":
showTopics();
break;

case "3":
    waitForQuestions();
    showHistory();
    break;
    
case "4":
running = false;
break;

default:
System.out.println("Invalid choice! Try again.");
}
}

// Stop the executor
// Wait for remaining question threads
waitForQuestions();

sc.close();

System.out.println("\nThank you for using Java AI Chatbot!");
}
// Main method
public static void main(String[] args) {

chatbot chatbot = new chatbot();

chatbot.start();
}
}
