public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}

/* //-> javac -d out src/HelloWorld.java
 * Let's understand this command:
 * Part	Meaning
 * javac	Java compiler
 * -d	Specifies destination directory
 * out	Where compiled files should go
 * src/HelloWorld.java	Your source file
 * */

/* // -> java -cp out HelloWorld
* Understand this command:
- java: Starts the JVM launcher.
- -cp: Specifies the classpath.
- out: Tells Java where to find compiled classes.
- HelloWorld: Class to execute.
* Important: You don't write HelloWorld.class in the command.
* You provide the class name without the extension.
* */