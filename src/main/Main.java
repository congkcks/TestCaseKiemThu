package main;

public class Main{

    // ================================
    // Bài 1: Giải phương trình bậc 2
    // ================================
    public static String solve(double a, double b, double c) {
        if (a == 0) {
            if (b == 0)
                return c == 0 ? "Vô số nghiệm" : "Vô nghiệm";
            else {
                double x = -c / b;
                return "Một nghiệm: x = " + x;
            }
        }
        double delta = b * b - 4 * a * c;
        if (delta < 0) return "Vô nghiệm";
        else if (delta == 0) {
            double x = -b / (2 * a);
            return "Một nghiệm kép: x = " + x;
        } else {
            double sqrtDelta = Math.sqrt(delta);
            double x1 = (-b + sqrtDelta) / (2 * a);
            double x2 = (-b - sqrtDelta) / (2 * a);
            return "Hai nghiệm phân biệt: x1 = " + x1 + ", x2 = " + x2;
        }
    }

    // ================================
    // Bài 2: Linear Search
    // ================================
    public static int linearSearch(int[] arr, int target, int n) {
        for (int i = 0; i < n; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    // ================================
    // Bài 3: Selection Sort
    // ================================
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) minIndex = j;
            }
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    // ================================
    // Bài 4: Merge 2 mảng đã sắp xếp
    // ================================
    public static void cal(int[] a, int n, int[] b, int m, int[] c) {
        int k = 0, i = 0, j = 0;
        while (i < n && j < m) {
            if (a[i] < b[j]) c[k++] = a[i++];
            else c[k++] = b[j++];
        }
        while (i < n) c[k++] = a[i++];
        while (j < m) c[k++] = b[j++];
    }

    // ================================
    // Bài 5: Tính số ngày giữa 2 ngày
    // ================================
    public static int calDays(int m1, int d1, int m2, int d2, int y) {
        int numDays;
        if (m2 == m1) numDays = d2 - d1;
        else {
            int m4 = y % 4;
            int m100 = y % 100;
            int m400 = y % 400;
            int[] daysIn = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
            if ((m4 == 0 && m100 != 0) || (m400 == 0)) daysIn[2] = 29;
            numDays = d2 + (daysIn[m1] - d1);
            int i = m1 + 1;
            while (i <= m2 - 1) {
                numDays += daysIn[i];
                i++;
            }
        }
        return numDays;
    }

    // ================================
    // Bài 6: Sum mảng
    // ================================
    public static int Sum(int[] a, int n) {
        int S, i;
        if (n == 0)
            return -1;
        S = 0;
        i = 0;
        while (i < n) {
            S = S + a[i];
            i++;
        }
        return S;
    }

    // ================================
    // Bài 7: GCD (Ước số chung lớn nhất)
    // ================================
    public static int gcd(int a, int b) {
        if (a == 0 || b == 0) {
            return a + b;
        }
        while (a != b) {
            if (a > b) a = a - b;
            else b = b - a;
        }
        return a;
    }

    // ================================
    // Bài 8: Kiểm tra số nguyên tố
    // ================================
    public static boolean isPrime(int number) {
        if (number < 2) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    // ================================
    // Bài 9: Fibonacci bằng mảng
    // ================================
    public static int fibonacciArray(int n) {
        if (n < 0) return -1;
        if (n == 0) return 0;
        if (n == 1) return 1;
        int[] fib = new int[n + 1];
        fib[0] = 0;
        fib[1] = 1;
        for (int i = 2; i <= n; i++) {
            fib[i] = fib[i - 1] + fib[i - 2];
        }
        return fib[n];
    }

    // ================================
    // Bài 10: Đếm substring
    // ================================
    public static int countSubstring(String str, String substr) {
        if (str == null || substr == null || substr.isEmpty()) {
            return -1;
        }
        int count = 0;
        int index = 0;
        while (index <= str.length() - substr.length()) {
            boolean match = true;
            for (int i = 0; i < substr.length(); i++) {
                if (str.charAt(index + i) != substr.charAt(i)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                count++;
                index++;
            } else {
                index++;
            }
        }
        return count;
    }
}
