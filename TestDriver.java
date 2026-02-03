public class TestDriver {
    public static void main(String[] args) {

        short number = 500;
        System.out.println(number);
        number = 10;
        System.out.println(number);

        HelloWorld hw = new HelloWorld(); // สร้าง object
        hw.greet();
        hw.showCurrentTime();
    }
}