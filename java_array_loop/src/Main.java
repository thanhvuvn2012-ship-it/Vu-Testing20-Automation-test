import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        vòng lặp
//        for (khuyên dùng cho automation test), while, do...while
//        b1: điều kiện bắt đầu vòng lặp
//        b2: tìm điều kiện kết thúc vòng lặp (QUAN TRỌNG)
//        b3: bước nhảy để tiến tới điều kiện dừng (QUAN TRỌNG)
//        for(<điều kiện bắt đầu vòng lặp>; <điều kiện dưng>; <bước nhảy>) {
//          // code o day
//        }
//        bài 1: in các số từ 1 đến 50
//        có biến chạy (i) để chạy xuyên suốt vòng lặp
//        b1: điều kiện bắt đầu vòng lặp: 1 = 1
//        b2: điều kiện dừng: i <= 50
//        b3: bước nhảy: i = i + 1 => i++
//        for (int i = 1; i <= 50; i++) {}
//        => TẠO FUNCTION CHO BÀI 1
        inSo1Den50();

//        bài 2: tính tổng các số từ 1 đến 50
//        b1: i = 1
//        b2: i <= 50
//        b3: i++
//        biến sum để cộng dồn các số từ 1 -> 50
        tong1Den50();

//        bài 3: tính tổng các số chẵn từ 1 -> 100
        tongChan1Den100();

//        bai 4 in bảng cừu chương bất kỳ (n: 2-> 9)

        inBangCuuChuong(5);


//        mảng-array
        int[] arr = {4, 1, 5, 8, 9, 10};
//        bài 1: in các số trong mảng
        for(int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        System.out.println("-------------------");

//        bài 2: in các số chẵn trong arr(mảng)
        for(int i = 0; i < arr.length; i++){
            if (arr[i] % 2 == 0) {
                System.out.println(arr[i]);
            }
        }

        System.out.println("-------------------");

//        bài 3: tìm số lớn nhất trong arr
//        lấy phần từ đầu tiên làm só "lớn nhất"
        int max = arr[0];
        for (int i = 0; i < arr.length; i++){
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("So lon nhat trong arr:" + max);

        System.out.println("-------------------");
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.println(arr[i]);
        }

//        bài 5: sắp xếp arr theo thứ tự tăng dần
//        dùng th viện của java để hỗ trợ săp xếp
//        => Arrays có ẵn của java
//        => sort()
//        LƯU Ý: hàm sort sẽ thay đổi vị trí các phan tử của mảng
//        KHUYÊN: sao chep ra mảng mới rồi sử dụng => copyOf
//        sao chep bao nhiêu phần tử của mảng cũ
        int[] copyArr = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copyArr);
//        in các phần tử của copyArr => toString()
        System.out.println(Arrays.toString(copyArr));

//        load du lieu len tu file csv, excel va luu vao java
//        hieu cach luu tru doi tuong vao java => object, json
//        doi tuong Users: taiKhoan, matKhau, expected
//        {"admin", "123456", "success"}
//        {"user", "123456", "fail"}
//        => LƯU THEO DẠNG MA TRẬN (MATRIX) => M (số hàng)xN (số cột)
//        String[][]
        String[][] dulieu = {
                {"admin", "123456", "success"},
                {"user", "123456", "fail"}
        };
//        dùng 2 vòng for lồng nhau
//        vòng for 1 => số hàng
//        vòng for 2 => số cột
        for (int hang = 0; hang < dulieu.length; hang++){
            for (int cot = 0; cot < dulieu[hang].length; cot++) {
                System.out.println(dulieu[hang][cot]);
            }
        }

//        ánh xạ automation test - selenium
//        TestNG
//        load dữ liệu => Object[][] của TestNG
    }

//    bài 4: đảo ngược mảng
//    4, 1, 5, 8, 9, 10
//    10, 9, 8, 5, 1, 4
//    b1: i = arr.length - 1 (index cuoi cua arr)
//    b2: i >= 0
//    b3 i--

    public  static  void inBangCuuChuong(int n) {
        if (n <2 || n > 9) {
            System.out.println("Nhap vao so tu 2 den 9");
            return; //dung ngay tai day vi n khong nam trong 2 -> 9
        }
        for (int i = 1; i <= 10; i++) {
//            cach 1: noi chuoi =>hoi phuc tap
//            System.out.println(n + "x" + i + "=" + n * i);

//            cach 2: dung String.format()
            String format = String.format("%d x %d = %d", n, i, n * i);
            System.out.println(format);
        }
    }

    public  static void tongChan1Den100() {
        int sum = 0;
        for (int i = 2; i <= 100; i += 2) {
            sum += i;
        }
        System.out.println("Tong cac so chan tu 1 den 100:" + sum);
    }

    public static void inSo1Den50() {
        System.out.println("In cac so tu 1 den 50");
        for (int i = 1; i <= 50; i++) {
            System.out.println(i);
        }
    }

    public static void tong1Den50() {
        int sum = 0;
        for (int i = 1; i <= 50; i++) {
            sum = sum + i; sum += i;
        }
        System.out.println("Tong cac so tu 1 den 50:" + sum);
    }


}