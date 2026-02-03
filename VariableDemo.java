/**
 * โปรแกรมสาธิตการประกาศตัวแปรแบบต่างๆ ใน Java
 */
public class VariableDemo {

    // ตัวแปร instance (ตัวแปรระดับ class)
    private String instanceVariable = "ฉันเป็นตัวแปร instance";

    // ตัวแปร static (ตัวแปรที่ใช้ร่วมกันทั้ง class)
    private static int staticVariable = 100;

    // ค่าคงที่ (constant) - ใช้ final
    private static final double PI = 3.14159;
    private static final String APP_NAME = "Variable Demo Program";

    public static void main(String[] args) {
        System.out.println("=== การประกาศตัวแปรแบบต่างๆ ใน Java ===\n");

        // 1. ตัวแปรชนิดตัวเลขจำนวนเต็ม (Integer Types)
        System.out.println("1. ตัวแปรชนิดตัวเลขจำนวนเต็ม:");
        byte byteVar = 127; // -128 ถึง 127
        short shortVar = 32000; // -32,768 ถึง 32,767
        int intVar = 2147483647; // -2^31 ถึง 2^31-1
        long longVar = 9223372036854775807L; // -2^63 ถึง 2^63-1

        System.out.println("  byte: " + byteVar);
        System.out.println("  short: " + shortVar);
        System.out.println("  int: " + intVar);
        System.out.println("  long: " + longVar);

        // 2. ตัวแปรชนิดตัวเลขทศนิยม (Floating-Point Types)
        System.out.println("\n2. ตัวแปรชนิดตัวเลขทศนิยม:");
        float floatVar = 3.14f; // ความแม่นยำ 6-7 หลัก
        double doubleVar = 3.141592653589793; // ความแม่นยำ 15 หลัก

        System.out.println("  float: " + floatVar);
        System.out.println("  double: " + doubleVar);

        // 3. ตัวแปรชนิดตัวอักษร (Character Type)
        System.out.println("\n3. ตัวแปรชนิดตัวอักษร:");
        char charVar1 = 'A';
        char charVar2 = 'ก';
        char charVar3 = '1';
        char charVar4 = '@';

        System.out.println("  char: " + charVar1 + ", " + charVar2 + ", " + charVar3 + ", " + charVar4);

        // 4. ตัวแปรชนิดบูลีน (Boolean Type)
        System.out.println("\n4. ตัวแปรชนิดบูลีน:");
        boolean boolVar1 = true;
        boolean boolVar2 = false;
        boolean boolVar3 = (10 > 5);

        System.out.println("  boolean: " + boolVar1 + ", " + boolVar2 + ", " + boolVar3);

        // 5. ตัวแปรชนิด String (Reference Type)
        System.out.println("\n5. ตัวแปรชนิด String:");
        String stringVar1 = "สวัสดีครับ";
        String stringVar2 = new String("Hello World");
        String stringVar3 = ""; // empty string

        System.out.println("  String: \"" + stringVar1 + "\"");
        System.out.println("  String: \"" + stringVar2 + "\"");
        System.out.println("  Empty String: \"" + stringVar3 + "\"");

        // 6. การประกาศตัวแปรหลายตัวพร้อมกัน
        System.out.println("\n6. การประกาศหลายตัวแปรพร้อมกัน:");
        int x = 10, y = 20, z = 30;
        String firstName = "สมชาย", lastName = "ใจดี";

        System.out.println("  x = " + x + ", y = " + y + ", z = " + z);
        System.out.println("  ชื่อ: " + firstName + " " + lastName);

        // 7. ตัวแปรแบบ final (ค่าคงที่)
        System.out.println("\n7. ตัวแปรแบบ final (ค่าคงที่):");
        final int MAX_STUDENTS = 50;
        final String SCHOOL_NAME = "โรงเรียนสาธิต";

        System.out.println("  MAX_STUDENTS = " + MAX_STUDENTS);
        System.out.println("  SCHOOL_NAME = " + SCHOOL_NAME);
        System.out.println("  PI = " + PI);

        // 8. ตัวแปร Array (อาร์เรย์)
        System.out.println("\n8. ตัวแปรแบบ Array:");
        int[] numbers = { 1, 2, 3, 4, 5 };
        String[] fruits = { "แอปเปิล", "กล้วย", "ส้ม" };
        double[] prices = new double[3];
        prices[0] = 10.5;
        prices[1] = 20.75;
        prices[2] = 15.25;

        System.out.print("  numbers: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.print("\n  fruits: ");
        for (String fruit : fruits) {
            System.out.print(fruit + " ");
        }
        System.out.print("\n  prices: ");
        for (double price : prices) {
            System.out.print(price + " ");
        }

        // 9. ตัวแปร static
        System.out.println("\n\n9. ตัวแปร static:");
        System.out.println("  staticVariable = " + staticVariable);
        System.out.println("  APP_NAME = " + APP_NAME);

        // 10. ตัวแปร instance (ต้องสร้าง object ก่อน)
        System.out.println("\n10. ตัวแปร instance:");
        VariableDemo demo = new VariableDemo();
        System.out.println("  instanceVariable = " + demo.instanceVariable);

        // 11. ตัวแปรแบบ var (Type Inference - Java 10+)
        System.out.println("\n11. ตัวแปรแบบ var (Type Inference):");
        var autoInt = 100; // Java รู้เองว่าเป็น int
        var autoString = "สวัสดี"; // Java รู้เองว่าเป็น String
        var autoDouble = 3.14; // Java รู้เองว่าเป็น double

        System.out.println("  var autoInt = " + autoInt + " (type: int)");
        System.out.println("  var autoString = " + autoString + " (type: String)");
        System.out.println("  var autoDouble = " + autoDouble + " (type: double)");

        // 12. ตัวแปร null
        System.out.println("\n12. ตัวแปร null:");
        String nullString = null;
        Integer nullInteger = null;

        System.out.println("  nullString = " + nullString);
        System.out.println("  nullInteger = " + nullInteger);

        System.out.println("\n=== จบการสาธิต ===");
    }
}
