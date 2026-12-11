/**
 * Valid identifiers, case sensitivity, and Unicode names.
 * Invalid ones are shown in comments because they would not compile.
 * Tutorial: https://tech-learn.dev/java/introduction/java-identifiers
 */
public class IdentifiersDemo {

    public static void main(String[] args) {
        // Valid
        int age = 25;
        int _count = 1;
        int $price = 100;
        int userName1 = 7;

        // Case sensitivity: four different variables
        int Age = 30, AGE = 35, aGe = 40;
        System.out.println("age=" + age + " Age=" + Age + " AGE=" + AGE + " aGe=" + aGe);
        System.out.println("_count=" + _count + " $price=" + $price + " userName1=" + userName1);

        // Unicode letters are legal (but use ASCII in real projects)
        int café = 10;
        int π = 3;
        int 数 = 5;
        System.out.println("café=" + café + " π=" + π + " 数=" + 数);

        // A Unicode escape in a name: A is 'A', so this declares "Bge"
        int Bge = 99;
        System.out.println("Bge=" + Bge);

        // Invalid (each is a compile error):
        // int 2fast = 10;     starts with a digit
        // int user-name = 0;  hyphen
        // int class = 5;      keyword
        // int _ = 1;          underscore alone is a keyword since Java 9
    }
}
