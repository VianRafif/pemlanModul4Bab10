import java.io.File;

public class UkuranFile {
    public static void main(String[] args) {
        String path = args.length > 0 ? args[0] : "test.txt";
        File f = new File(path);
        if (!f.exists()) {
            System.out.println("File tidak ditemukan: " + path);
            return;
        }

        long bytes = f.length();
        long oneMB = 1024 * 1024;

        if (bytes < oneMB) {
            double kb = bytes / 1024.0;
            System.out.printf("Ukuran file: %.2f KB\n", kb);
        } else {
            double mb = bytes / (1024.0 * 1024.0);
            System.out.printf("Ukuran file: %.2f MB\n", mb);
        }
    }
}
