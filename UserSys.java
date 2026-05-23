package UserSystem;
import java.util.Scanner;
class CustomAgeException extends Exception {

    public CustomAgeException(String message) {
        super(message);
    }
}
public class UserSys {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Adinizi daxil edin:");
            String name = scanner.next();
            if (name.length() <= 2) {
                throw new Exception("adınızın uzunluğu minumum 3 hərfdən ibarət olmalıdır ");
            }

            System.out.println("Yasinizi daxil edin:");
            int age = scanner.nextInt();
            try{
            if (age < 12) {
                throw new CustomAgeException("yaşınız 12 dən aşağı ola bilməz ");
            }
            }
             catch(CustomAgeException e) {

                 System.out.println(e.getMessage());
             }
                System.out.println("Soyadinizi daxil edin:");
                String surname = scanner.next();
                try {
                    if (surname.length() <= 4) {
                        throw new Exception("soyadınızın uzunluğu minumum 5 hərfdən ibarət olmalıdır ");
                    }
                } catch (Exception x) {
                    System.out.println(x.getMessage());
                }
                System.out.println("Uğurla qeydiyyatdan keçdiniz!");

                System.out.println("İstifadəçi məlumatları:");
                System.out.println("Ad: " + name);
                System.out.println("Soyad: " + surname);
                System.out.println("Yaş: " + age);



        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
