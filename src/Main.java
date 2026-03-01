public class Main {
    public static void main(String[] args) {
        // Задача 1: объявление массивов.
        int[] intArray = new int[]{1, 2, 3};
        double[] doubleArray = {1.57, 7.654, 9.986};
        String[] stringArray = {"яблоко", "банан", "вишня"}; // произвольный массив

        // Задача 2: печать в прямом порядке.
        System.out.println("Задача 2 (прямой порядок):");
        printArray(intArray);
        printArray(doubleArray);
        printArray(stringArray);
        System.out.println();

        // Задача 3: печать в обратном порядке.
        System.out.println("Задача 3 (обратный порядок):");
        printReverseArray(intArray);
        printReverseArray(doubleArray);
        printReverseArray(stringArray);
        System.out.println();

        // Задача 4: преобразование нечётных чисел в чётные.
        for (int i = 0; i < intArray.length; i++) {
            if (intArray[i] % 2 != 0) {
                intArray[i] += 1;
            }
        }
        System.out.println("Задача 4 (изменённый первый массив):");
        printArray(intArray);
    }

    // Универсальный метод для печати массива целых чисел.
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    // Для вещественных чисел.
    public static void printArray(double[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    // Для строк.
    public static void printArray(String[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    // Методы для обратного порядка.
    public static void printReverseArray(int[] arr) {
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    public static void printReverseArray(double[] arr) {
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    public static void printReverseArray(String[] arr) {
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}