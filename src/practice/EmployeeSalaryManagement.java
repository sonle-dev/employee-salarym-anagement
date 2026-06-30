package practice;

import java.util.Scanner;

public class EmployeeSalaryManagement {

    // 1. Hàm xem danh sách lương (In đúng định dạng mẫu)
    public static void printSalaries(double[] salaries) {
        System.out.println("Danh sách lương nhân viên:");
        for (int i = 0; i < salaries.length; i++) {
            System.out.println("Nhân viên " + (i + 1) + ": " + salaries[i]);
        }
    }

    // 2. Thuật toán Bubble Sort sắp xếp lương
    public static void sortSalaries(double[] salaries, boolean ascending) {
        int n = salaries.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (ascending) {
                    if (salaries[j] > salaries[j + 1]) {
                        double temp = salaries[j];
                        salaries[j] = salaries[j + 1];
                        salaries[j + 1] = temp;
                    }
                } else {
                    if (salaries[j] < salaries[j + 1]) {
                        double temp = salaries[j];
                        salaries[j] = salaries[j + 1];
                        salaries[j + 1] = temp;
                    }
                }
            }
        }
    }

    // 3. Thuật toán Tìm kiếm tuyến tính (Linear Search)
    public static int linearSearch(double[] salaries, double target) {
        for (int i = 0; i < salaries.length; i++) {
            if (salaries[i] == target) {
                return i;
            }
        }
        return -1;
    }

    // Hàm kiểm tra mảng đã sắp xếp tăng dần chưa để áp dụng Binary Search
    public static boolean isSortedAscending(double[] salaries) {
        for (int i = 0; i < salaries.length - 1; i++) {
            if (salaries[i] > salaries[i + 1]) {
                return false;
            }
        }
        return true;
    }

    // 4. Thuật toán Tìm kiếm nhị phân (Binary Search)
    public static int binarySearch(double[] salaries, double target) {
        int left = 0;
        int right = salaries.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (salaries[mid] == target) {
                return mid;
            }
            if (salaries[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Bước nhập liệu đầu tiên đúng chuẩn yêu cầu
        System.out.print("Nhập số lượng nhân viên: ");
        int n = scanner.nextInt();
        double[] salaries = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập lương nhân viên " + (i + 1) + ": ");
            salaries[i] = scanner.nextDouble();
        }

        int choice;
        do {
            // Menu hiển thị đúng chuẩn text trong ảnh mẫu
            System.out.println("\n--- QUẢN LÝ LƯƠNG NHÂN VIÊN ---");
            System.out.println("1. Xem danh sách lương");
            System.out.println("2. Sắp xếp lương");
            System.out.println("3. Tìm kiếm lương cụ thể");
            System.out.println("4. Thống kê lương");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    printSalaries(salaries);
                    break;
                case 2:
                    System.out.println("Chọn cách sắp xếp:");
                    System.out.println("1. Tăng dần");
                    System.out.println("2. Giảm dần");
                    int sortChoice = scanner.nextInt();
                    sortSalaries(salaries, sortChoice == 1);
                    System.out.println(sortChoice == 1 ? "Đã sắp xếp lương tăng dần." : "Đã sắp xếp lương giảm dần.");
                    break;
                case 3:
                    System.out.print("Nhập lương cần tìm: ");
                    double target = scanner.nextDouble();

                    // Tìm kiếm tuyến tính
                    int posLinear = linearSearch(salaries, target);
                    if (posLinear != -1) {
                        System.out.println("Linear Search: Tìm thấy tại vị trí " + (posLinear + 1));
                    } else {
                        System.out.println("Linear Search: Không tìm thấy");
                    }

                    // Tìm kiếm nhị phân
                    if (isSortedAscending(salaries)) {
                        int posBinary = binarySearch(salaries, target);
                        if (posBinary != -1) {
                            System.out.println("Binary Search (mảng tăng dần): Tìm thấy tại vị trí " + (posBinary + 1));
                        } else {
                            System.out.println("Binary Search (mảng tăng dần): Không tìm thấy");
                        }
                    } else {
                        System.out.println("Binary Search (mảng tăng dần): Không tìm thấy");
                    }
                    break;
                case 4:
                    double total = 0;
                    double max = salaries[0];
                    double min = salaries[0];
                    for (double s : salaries) {
                        total += s;
                        if (s > max) max = s;
                        if (s < min) min = s;
                    }
                    double avg = total / salaries.length;
                    int countAboveAvg = 0;
                    for (double s : salaries) {
                        if (s > avg) countAboveAvg++;
                    }

                    // In kết quả thống kê trùng khít ảnh mẫu
                    System.out.println("Tổng lương: " + total);
                    System.out.println("Lương trung bình: " + avg);
                    System.out.println("Lương cao nhất: " + max);
                    System.out.println("Lương thấp nhất: " + min);
                    System.out.println("Số nhân viên có lương trên trung bình: " + countAboveAvg);
                    break;
                case 5:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại!");
                    break;
            }
        } while (choice != 5);

        scanner.close();
    }
}