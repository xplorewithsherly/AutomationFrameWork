package JavaTrainings;
    public class PrimitiveTypesDemo {
        String StudentName = "Pranay";
        PrimitiveTypesDemo () {

            // 1. byte (1 byte)
            byte b = 10;                   // declaration + initialization
            System.out.println("byte: " + b);

            // 2. short (2 bytes)
            short s = 1000;
            System.out.println("short: " + s);

            // 3. int (4 bytes)
            int i = 100000;
            System.out.println("int: " + i);

            // 4. long (8 bytes → needs 'L' at end)
            long l = 10000000000L;
            System.out.println("long: " + l);

            // 5. float (4 bytes → needs 'f' at end)
            float f = 3.14f;
            System.out.println("float: " + f);

            // 6. double (8 bytes)
            double d = 3.14159265359;
            System.out.println("double: " + d);

            // 7. char (2 bytes → single character / Unicode)
            char c1 = 'A';       // directly
            char c2 = 97;        // ASCII value → 'a'
            System.out.println("char1: " + c1);
            System.out.println("char2: " + c2);

            // 8. boolean (true / false)
            boolean flag1 = true;
            boolean flag2 = false;
            System.out.println("boolean1: " + flag1);
            System.out.println("boolean2: " + flag2);
        }
    }

