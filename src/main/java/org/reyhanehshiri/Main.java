package org.reyhanehshiri;
import java.util.Arrays;
//  پروژه NDArray ساختمان داده و الگوریتم ها
// ریحانه شیری / شماره دانشجویی : 4042023016
// testing ...
public class Main {
    public static void main(String[] args) {
        System.out.println("\n تست آرایه سه‌بعدی (3 در 3 در 2) همان [3,3,2] از جنس عدد ");
        NDArray<Integer> cube = new NDArray<>(3, 3, 2);

        cube.assign(98, 0, 1, 1);
        cube.assign(99, 1, 2, 1);

        System.out.println("[0,1,1] مقدار خانه " + cube.read(0, 1, 1));
        System.out.println("[1,2,1] مقدار خانه " + cube.read(1, 2, 1));
        System.out.println("مقدار خانه مقداردهی نشده " + cube.read(0, 0, 0)); // null

        System.out.println("\n تست : بررسی مدیریت خطاها (Exceptions)");

        // تست خطای بعد منفی
        try {
            new NDArray<>(2, -2);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // تست تعداد ایندکس اشتباه
        try {
            cube.read(1); // مکعب 3 بعد دارد اما 1 ایندکس فرستادیم
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // تست ایندکس خارج از محدوده (Out of Bounds)
        try {
            cube.assign(100, 1,1,2);
            // ستون2 وجود نداره محدوده ستون از 0 تا1 یعنی فقط ستون 0 و 1 است
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
