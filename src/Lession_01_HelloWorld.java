public class Lession_01_HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}

/* //-> javac -d out src/Lession_01_HelloWorld.java
 * Let's understand this command:
 * Part	Meaning
 * javac	Java compiler
 * -d	Specifies destination directory
 * out	Where compiled files should go
 * src/Lession_01_HelloWorld.java	Your source file
 * */

/* // -> java -cp out Lession_01_HelloWorld
* Understand this command:
- java: Starts the JVM launcher.
- -cp: Specifies the classpath.
- out: Tells Java where to find compiled classes.
- Lession_01_HelloWorld: Class to execute.
* Important: You don't write Lession_01_HelloWorld.class in the command.
* You provide the class name without the extension.
* */