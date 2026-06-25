public class StringMethodsDemo {
    public static void main(String[] args) {

        String str = " Hello Java ";

        // length()
        System.out.println("Length: " + str.length());

        // charAt()
        System.out.println("charAt(2): " + str.charAt(2));

        // substring()
        System.out.println("substring(1): " + str.substring(1));
        System.out.println("substring(1,6): " + str.substring(1, 6));

        // toUpperCase()
        System.out.println("Uppercase: " + str.toUpperCase());

        // toLowerCase()
        System.out.println("Lowercase: " + str.toLowerCase());

        // trim()
        System.out.println("Trim: '" + str.trim() + "'");

        // replace()
        System.out.println("Replace: " + str.replace("Java", "World"));

        // contains()
        System.out.println("Contains Java: " + str.contains("Java"));

        // equals()
        String s1 = "Java";
        String s2 = "Java";
        System.out.println("Equals: " + s1.equals(s2));

        // equalsIgnoreCase()
        String s3 = "java";
        System.out.println("Equals Ignore Case: " + s1.equalsIgnoreCase(s3));

        // startsWith()
        System.out.println("Starts With ' He': " + str.startsWith(" He"));

        // endsWith()
        System.out.println("Ends With 'va ': " + str.endsWith("va "));

        // indexOf()
        System.out.println("Index Of 'a': " + str.indexOf('a'));

        // lastIndexOf()
        System.out.println("Last Index Of 'a': " + str.lastIndexOf('a'));

        // isEmpty()
        String empty = "";
        System.out.println("Is Empty: " + empty.isEmpty());

        // concat()
        System.out.println("Concat: " + s1.concat(" Programming"));

        // split()
        String fruits = "Apple,Banana,Mango";
        String[] arr = fruits.split(",");

        System.out.println("Split Result:");
        for (String fruit : arr) {
            System.out.println(fruit);
        }

        // compareTo()
        System.out.println("CompareTo: " + "ABC".compareTo("ABD"));
    }
}