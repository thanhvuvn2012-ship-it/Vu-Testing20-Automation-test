import java.util.Scanner;



//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//tên class phải trùng vơ tên file
public class Main {
//    tên main không được sửa vì đây là nơi java sẽ chạy code
    public static void main(String[] args) {
//        đây là comment code
//        java sẽ không đi qua những comment code này
//        Ctrl + ? - windows
//        Cmd + ? - mac
//        làm quen in dữ liệu ra màn hình terminal
        System.out.println("hello world");

        System.out.println("tôi tên là Vu");
        System.out.println("tôi học khóa fullstack testing");

//        1. học khai báo biến
//        số (số nguyên, số thực, chuỗi, ký tự)
//        <kiểu dữ liệu> <tên biến>;
//        <kiểu dữ liệu> <tên biến> = <giá trị mặc định>;
        int soTestCase = 10;
        String ten = "Nguyễn Văn A";
        double thoiGian = 10.5;
        boolean isTrue = true;
        System.out.println(soTestCase);
        System.out.println(ten);
        System.out.println(thoiGian);
        System.out.println(isTrue);

//        ép kiểu
//        số thực -> số nguyên
        int a = (int) 10.5;
//        chuỗi => số
        int timeout = Integer.parseInt("10");
//        số => chuỗi
        String num = String.valueOf(10);
//        Base_URL, Timeout, Username, Token,....
        final String Base_URL = "https://demo5.cybersoft.edu.vn";

//                in chuột - 150000 - true
        String tenSanPham = "chuot";
        int giaTien = 150000;
        boolean isThanhToan = true;
        System.out.println(tenSanPham + "-" + giaTien + "-" + isThanhToan);

//        nhập dữ liệu từ bàn phím
//        => Scanner
//        B1: tạo đối tượng Scanner
        Scanner scanner = new Scanner(System.in);
//        nhập dữ liệu từ bàn phím => label, thông báo cho user biết là nhập cái gì
        System.out.println("Moi ban nhap so: ");
        int number1 = Integer.parseInt(scanner.nextLine());
        System.out.println(number1);

        System.out.println("Moi ban nhap ho ten: ");
        String name = scanner.nextLine();
        System.out.println(name);
//        LƯU Ý: nếu vừa nhập số vừa nhập chữ
//        - dùng nextLine() để nhập chữ
//        - nơi nào dùng kiểu dữ liệu => convert về kiểu tương ứng
//        vd: Integer.parseInt(scanner.nextLine());
//        Double.parseDouble(scanner.nextLine());
//        Boolean.parseBoolean(scanner.nextLine());
//        System.out.println("Moi ban nhap so thuc");
//        double number2 = Double.parseDouble(scanner.nextLine());
//        System.out.println(number2);

//
        int num3 = 10;
        int num4 = 11;
        int sum = num3 + num4;
        System.out.println("Tong 2 so num3 va num4 la" + sum);
//        cách 2: khong tao bien Sum, gan truc tiep trong println
        System.out.println("Tong 2 so num3 va num4 la" + (num3 + num4));
        num3 += 1; // num3 = num3 + 1
        num3 += 10; // num3 = num3 + 10
        num3++; // num3 = num3 + 1
        ++num3; // num3 = num3 + 1

        int num5 = 10;
        int num6 = num5++; // gán giá trị num5 (10) cho num6 (11), tăng num5 len 1 đơn vị (11)
        System.out.println(num5); // 11
        System.out.println(num6); // 10

        int num7 = ++num5; //tăng num5 lên 1 đơn vị, sau đó gán cho num7
//        phép trừ tương tự
//        Lưu Ý: phép nhân và chia không có (**, //, %% => sai)
//        num7 *=2, num7 /+2, num7 %=2

//        phép toán logic
        int expected = 200;
        int actual = 404;
        boolean result1 = expected == actual; //false
        boolean result2 = expected != actual; //true
//        LƯU : CÁC PHÉP TOÁN SO SÁNH LUÔN ĐI KÈM VỚI CONDITION STATEMENT
//        VÀ TOÁN TỬ BA NGÔI(BẢN RÚT GỌN CỦA IF-ELSE)
//        nối nhiều điều kiện với nhau (&&, ||)
//        &&: chỉ là TRUE khi các điều kiện đều là TRUE
//        true && true = true, false && true = false, true && false = false
//        ||: chỉ FALSE khi các điều kiện đều là FALSE
//        false || false = false, true || false = true, false || true = true
//        | (phủ định) => làm gọn code
//        if (expected == false) => if (!expected)

//        if-else statement
//        bài 1: kiểm tra tính chẵn lẻ của số nguyên
        int soNguyen = 10;
        kiemTraChanLe(soNguyen);

//        bai 2: xep loai hoc luc của hoc sinh dua vao diem trung binh
//        9 <= diem TB <= 10 => Xuat Sac
//        9 <= diemTB < 9 => GIOI
//        6.5 <= diemTB < 8 => Kha
//        5 <= diemTB < 6.5 => Trung Binh
//        diemTB < 5 => Yeu
//        Cách 1: if - else if -...- else
        double diemTB = 7.5;
//        truong hop 1: 9 -> 10
//        Lưu ý: java khong hỗ trợ viết 9 <= diemTB <= 10
//        => tách thành 2 điêều kiện. Do cần thỏa cả 2 điều kiện
//        => dùng && để nối 2 điều kiện
//        Tester can phai kiem tra 0 <= diemTB <= 10
//        neu ngoai rang tren => bao loi

        xepLoaiHocLuc(diemTB);

//        bai 3: tim số lơ nhất trong 3 số nguyên
        int so1 = 5;
        int so2 = 2;
        int so3 = 10;
//        maximum = 10
//        gán 1 số bất kỳ làm số "lớn nhất"
//        lấy số này và so sánh với các ố còn lại
//        nếu số đang xét > số "lớn nhất" => gán số đang xét là số lớn nhất
//        ngược lại => bỏ qua và xét tiếp các số còn lại
//        cách này sẽ dùng cho việc duyệt mảng số...
        int maximum = soLonNhat(so1, so2, so3);
        System.out.println("So lon nhat la: " + maximum);

//        Viết hàm
//        Hiện tại: trong hàm main có quá nhiêu dòng code, muốn chạy dòng code
//        nào thì phải comment code ở dòng khác...
//        => quá cồng kểnh, phức tạp, khó đọc
//        giải quyết: tách nhỏ các dòng code thaành từng hàm riêng lẻ
//        muốn dùng thì gọi hàm
//        cú pháp
//        <phạm vi truy cập: public(hay dùng), private, protected> <kiểu dữ liệu hàm> <tên hàm>(<chứa các tham số>) {
//            logic code
//        }

    }
//      bài 1: viết hàm kiểm tra tính chẵn lẻ của một số nguyên
//      nguyên tắc mô hình 3 khối
//      input - output - process
//      input: số nguyên -> int soNguyen -> tham số của hàm
//      output: tùy yêu cầu
//          - in true /false => boolean -> kiểu dữ liệu của hàm
//          - in thong báo => void
//      process:
//          soNguyen % 2 == 0 => số chẵn
//          ngược lại => số lẻ
    public static void kiemTraChanLe(int soNguyen) {
        if (soNguyen % 2 == 0) {
            System.out.println("So" + soNguyen + "la so chan");
        } else {
            System.out.println("So" + soNguyen + "la so le");
        }
    }

//      bài 2: tìm số lớn nhất trong 3 số
//      input: 2 số nguyên, int so1, int so2, int so3
//      output: số lớn nhất => kiểu dữ liệu: int
//      process: ....
    public static int soLonNhat(int so1, int so2, int so3) {
        int maximum = so1;
        if (so2 > maximum) {
            maximum = so2;
        }
        if (so3 > maximum) {
            maximum = so3;
        }
        return maximum;
    }

//      bai 3: xếp loại học lực học sinh ựa vào điểm TB
//      input: double diemTB
//      output: in ra học lực => void
//      process:
    public static void xepLoaiHocLuc(double diemTB) {
        if(9 <= diemTB && diemTB <= 10) {
            System.out.println("Xuat Sac");
        } else if (8 <= diemTB && diemTB < 9) {
            System.out.println("Gioi");
        } else if ( 6.5 <= diemTB && diemTB < 8) {
            System.out.println("Kha");
        } else if (5 <= diemTB && diemTB < 6.5) {
            System.out.println("Trung Binh");
        } else { // dung cho dieu kien sau cung
            System.out.println("Yeu");
        }
    }
//    Cách 2: Switch Case
    String browser = "Chrome";
    switch (browser) {
        case "chrome":
            System.out.println("Moi ban dung trinh duyet chrome");
            break;
        case "firefox":
            System.out.println("Moi ban dung trinh duyet firefox");
            break;
        default:
            System.out.println("Moi ban dung trinh duyet khac");
    }
}