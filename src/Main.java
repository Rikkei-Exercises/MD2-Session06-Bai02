import java.util.Scanner;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String fullName = "";
        String email = "";
        String phone = "";
        String password = "";
        int choice;

        do {
            System.out.println("******************* QUẢN LÝ NGƯỜI DÙNG *****************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    // Nhập thông tin người dùng
                    System.out.print("Nhập họ và tên: ");
                    fullName = scanner.nextLine();

                    System.out.print("Nhập email: ");
                    email = scanner.nextLine().trim();

                    System.out.print("Nhập số điện thoại: ");
                    phone = scanner.nextLine().trim();

                    System.out.print("Nhập mật khẩu: ");
                    password = scanner.nextLine().trim();

                    System.out.println("Nhập thông tin người dùng thành công!");
                    break;

                case 2:
                    // Chuẩn hóa họ tên: xóa khoảng trắng thừa, viết hoa chữ cái đầu mỗi từ
                    StringBuilder nameBuilder = new StringBuilder();
                    String[] nameParts = fullName.trim().split("\\s+");

                    for (int i = 0; i < nameParts.length; i++) {
                        String part = nameParts[i].toLowerCase();
                        String firstLetter = part.substring(0, 1).toUpperCase();
                        String remainingLetters = part.substring(1);

                        nameBuilder.append(firstLetter);
                        nameBuilder.append(remainingLetters);

                        if (i < nameParts.length - 1) {
                            nameBuilder.append(" ");
                        }
                    }

                    fullName = nameBuilder.toString();
                    System.out.println("Họ tên sau khi chuẩn hóa: " + fullName);
                    break;

                case 3:
                    // Kiểm tra email hợp lệ
                    String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
                    boolean isEmailValid = Pattern.matches(emailRegex, email);

                    StringBuffer emailMessage = new StringBuffer();
                    emailMessage.append("Email \"").append(email).append("\" ");
                    emailMessage.append(isEmailValid ? "hợp lệ." : "không hợp lệ.");

                    System.out.println(emailMessage.toString());
                    break;

                case 4:
                    // Kiểm tra số điện thoại di động Việt Nam hợp lệ
                    String phoneRegex = "^(0)(3[2-9]|5[2|5|6|8|9]|7[0|6|7|8|9]|8[1-9]|9[0-9])[0-9]{7}$";
                    boolean isPhoneValid = Pattern.matches(phoneRegex, phone);

                    StringBuffer phoneMessage = new StringBuffer();
                    phoneMessage.append("Số điện thoại \"").append(phone).append("\" ");
                    phoneMessage.append(isPhoneValid ? "hợp lệ." : "không hợp lệ.");

                    System.out.println(phoneMessage.toString());
                    break;

                case 5:
                    // Kiểm tra mật khẩu hợp lệ: tối thiểu 8 ký tự, có chữ thường, chữ hoa, số và ký tự đặc biệt
                    String passwordRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*(),.?\":{}|<>]).{8,}$";
                    boolean isPasswordValid = Pattern.matches(passwordRegex, password);

                    StringBuffer passwordMessage = new StringBuffer();
                    passwordMessage.append("Mật khẩu ");
                    passwordMessage.append(isPasswordValid ? "hợp lệ." : "không hợp lệ.");

                    System.out.println(passwordMessage.toString());
                    break;

                case 6:
                    System.out.println("Chương trình kết thúc");
                    System.exit(0);

                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại!");
            }
        } while (true);
    }
}