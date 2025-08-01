package t04_FileReading_seperateClasses;

public class C12_Test {
    public static void main(String[] args) {
        String key = "Chrome";
        C11_FileReader obj = new C11_FileReader();
        obj.getProperty(key);
        C10_BrowserFactory obj1 = new C10_BrowserFactory();
        obj1.getBrowser(key);
    }
}
