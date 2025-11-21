import java.io.*;
import java.util.Scanner;

public class Main {

    public static void writeTextFile(String filePath, String content) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(content);
            System.out.println("✅ Teks disimpan ke file teks.");
        } catch (IOException e) {
            System.out.println("❌ Gagal menulis file teks: " + e.getMessage());
        }
    }

    public static void readTextFile(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            System.out.println("\n📄 Isi file teks:");
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("❌ Gagal membaca file teks: " + e.getMessage());
        }
    }

    public static void writeBinaryFile(String filePath, String content) {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(filePath))) {
            dos.writeInt(content.length());
            for (char c : content.toCharArray()) {
                dos.writeChar(c);
            }
            System.out.println("✅ Data disimpan ke file biner.");
        } catch (IOException e) {
            System.out.println("❌ Gagal menulis file biner: " + e.getMessage());
        }
    }

    public static String readBinaryFile(String filePath) {
        StringBuilder result = new StringBuilder();
        try (DataInputStream dis = new DataInputStream(new FileInputStream(filePath))) {
            int length = dis.readInt();
            for (int i = 0; i < length; i++) {
                char c = dis.readChar();
                result.append(c);
            }
        } catch (IOException e) {
            System.out.println("❌ Gagal membaca file biner: " + e.getMessage());
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String textFile = "output.txt";
        String binaryFile = "output.dat";

        // Langkah 1: Minta input dan simpan ke dua file
        System.out.print("Masukkan teks untuk disimpan: ");
        String input = scanner.nextLine();

        writeTextFile(textFile, input);
        writeBinaryFile(binaryFile, input);

        readTextFile(textFile);

        // Langkah 2: Minta user mengetik ulang isi file biner
        System.out.print("\nSilakan ketik ulang isi file biner: ");
        String userTyped = scanner.nextLine();

        // Langkah 3: Bandingkan dengan isi file biner asli
        String binaryContent = readBinaryFile(binaryFile);

        if (userTyped.equals(binaryContent)) {
            System.out.println("✅ Isi cocok! File biner berisi: " + binaryContent);
        } else {
            System.out.println("❌ Isi tidak cocok! File biner sebenarnya berisi: " + binaryContent);
        }

        scanner.close();
    }
}