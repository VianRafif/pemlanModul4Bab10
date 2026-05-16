import java.io.File;

public class ListFiles {
    public static void main(String[] args) {
        String dirPath = args.length > 0 ? args[0] : ".";
        File dir = new File(dirPath);

        if (!dir.exists()) {
            System.out.println("Direktori tidak ditemukan: " + dirPath);
            return;
        }

        if (!dir.isDirectory()) {
            System.out.println("Bukan direktori: " + dirPath);
            return;
        }

        File[] files = dir.listFiles();
        if (files == null) {
            System.out.println("Tidak dapat membaca isi direktori: " + dirPath);
            return;
        }

        for (File f : files) {
            System.out.println(f.getName());
        }
    }
}
