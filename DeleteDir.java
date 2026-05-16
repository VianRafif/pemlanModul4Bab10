import java.io.File;

public class DeleteDir {
    public static void main(String[] args) {
        String path = args.length > 0 ? args[0] : "temp_delete_dir";
        File dir = new File(path);

        if (!dir.exists()) {
            System.out.println("Direktori tidak ditemukan: " + path);
            return;
        }

        if (!dir.isDirectory()) {
            System.out.println("Bukan direktori: " + path);
            return;
        }

        File[] files = dir.listFiles();
        if (files == null) {
            System.out.println("Tidak dapat membaca isi direktori: " + path);
            return;
        }

        boolean allDeleted = true;
        for (File f : files) {
            if (f.isFile()) {
                if (f.delete()) {
                    System.out.println("Dihapus: " + f.getName());
                } else {
                    System.out.println("Gagal menghapus: " + f.getName());
                    allDeleted = false;
                }
            } else {
                System.out.println("Lewati (bukan file): " + f.getName());
                allDeleted = false;
            }
        }

        if (dir.delete()) {
            System.out.println("Direktori dihapus: " + path);
        } else {
            if (allDeleted) {
                System.out.println("Direktori kosong tetapi gagal dihapus: " + path);
            } else {
                System.out.println("Direktori tidak kosong atau tidak dapat dihapus: " + path);
            }
        }
    }
}
