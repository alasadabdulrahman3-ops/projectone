package BIG;

import java.util.Random;

public class myData {
    
    Random rand = new Random(); 
    
    String myname = "abdulrahman"; 
    
    // بيانات الأسماء
    String[] firstNames = {"shatha", "zainab", "ayham", "abdulrahman", "ammar", "sana", "khaled"};
    String[] lastNames  = {"Mohammad", "mahmoud", "ali", "omar", "anas", "rami"};

    // لتوليد رقم عشوائي للإيميل واسم المستخدم
    int randomNumberForTheEmail = rand.nextInt(19845);
    String domain = "@gmail.com"; 
    
    int randomFirstNameIndex = rand.nextInt(firstNames.length);
    int randomLastNameIndex  = rand.nextInt(lastNames.length);
    
    // أسماء عشوائية
    String TheFirstName = firstNames[randomFirstNameIndex];
    String TheLastName  = lastNames[randomLastNameIndex];
    
    // الإيميل الناتج
    String TheEmail = TheFirstName + TheLastName + randomNumberForTheEmail + domain; 
    
    // باقي البيانات
    String TelePhone   = "96279770023";
    String TheFaxNumber = "133810"; 
    String TheAddressOne = "Amman - Jordan";

    // المحافظة (index عشوائي)
    int theSelectStateIndex = rand.nextInt(1, 10); 
    
    String postalCode = "19880";
    
    // اليوزرنيم والباسوورد
    String LOGINAME = TheFirstName + TheLastName + randomNumberForTheEmail; 
    String Password = "P@$$w0rd";
    
    // الرسائل المتوقعة للتحقق
    String ExpectedTextForTheSignUp = "YOUR ACCOUNT HAS BEEN CREATED!";
    String TheLogoutMessage = "You have been logged off your account. It is now safe to leave the computer.";
    String welcomemessage   = "Welcome back " + TheFirstName;
}
