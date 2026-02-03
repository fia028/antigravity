package com.example.demo;

import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * โปรแกรม Java อย่างง่ายที่แสดงการใช้งาน package, import, class, main และ method
 */
public class SimpleJavaProgram {
    
    // ตัวแปร instance
    private String userName;
    
    // Constructor
    public SimpleJavaProgram(String userName) {
        this.userName = userName;
    }
    
    /**
     * Main method - จุดเริ่มต้นของโปรแกรม
     */
    public static void main(String[] args) {
        System.out.println("=== ยินดีต้อนรับสู่โปรแกรม Java ===\n");
        
        // สร้าง Scanner สำหรับรับ input
        Scanner scanner = new Scanner(System.in);
        
        // รับชื่อผู้ใช้
        System.out.print("กรุณาใส่ชื่อของคุณ: ");
        String name = scanner.nextLine();
        
        // สร้าง object ของ class
        SimpleJavaProgram program = new SimpleJavaProgram(name);
        
        // เรียกใช้ method ต่างๆ
        program.greetUser();
        program.showCurrentDateTime();
        program.calculateSum(10, 20);
        program.displaySquare(5);
        
        // ปิด scanner
        scanner.close();
        
        System.out.println("\n=== ขอบคุณที่ใช้โปรแกรม ===");
    }
    
    /**
     * Method สำหรับทักทายผู้ใช้
     */
    public void greetUser() {
        System.out.println("\nสวัสดีคุณ " + userName + "! 👋");
        System.out.println("ยินดีที่ได้รู้จักครับ");
    }
    
    /**
     * Method สำหรับแสดงวันที่และเวลาปัจจุบัน
     */
    public void showCurrentDateTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String formattedDateTime = now.format(formatter);
        
        System.out.println("\nวันที่และเวลาปัจจุบัน: " + formattedDateTime);
    }
    
    /**
     * Method สำหรับคำนวณผลรวม
     * @param a ตัวเลขที่ 1
     * @param b ตัวเลขที่ 2
     * @return ผลรวมของ a และ b
     */
    public int calculateSum(int a, int b) {
        int sum = a + b;
        System.out.println("\nการคำนวณ: " + a + " + " + b + " = " + sum);
        return sum;
    }
    
    /**
     * Method สำหรับคำนวณและแสดงกำลังสอง
     * @param number ตัวเลขที่ต้องการยกกำลังสอง
     */
    public void displaySquare(int number) {
        int square = number * number;
        System.out.println("กำลังสองของ " + number + " = " + square);
    }
}
