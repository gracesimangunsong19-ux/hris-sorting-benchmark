/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package belajar.coding.employee;

/**
 *
 * @author DeLL
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DeLL
 */
import java.io.*;
import java.util.*;

public class MainApp {
    public static void main(String[] args) {
        // 1. Load dataset dari CSV (atau fallback ke generator realistis jika file belum ada)
        List<Employee> baseData = loadDatasetOrGenerate("employee_data.csv");

        Scanner scanner = new Scanner(System.in);
        HRISSorter sorter = new HRISSorter(new SelectionSortStrategy());

        System.out.println("=== APLIKASI HRIS: URUTKAN KARYAWAN BERDASARKAN DEPARTEMEN ===");
        System.out.println("1. Jalankan Pengurutan Interaktif (Pilih Algoritma)");
        System.out.println("2. Jalankan Benchmark Otomatis (n = 100 s.d. 1000, Best/Avg/Worst)");
        System.out.print("Pilih menu (1/2): ");
        int choice = scanner.nextInt();

        if (choice == 1) {
            System.out.print("Pilih Algoritma (1 = Selection Sort, 2 = Quick Sort): ");
            int algoChoice = scanner.nextInt();
            if (algoChoice == 2) {
                sorter.setStrategy(new QuickSortStrategy());
            } else {
                sorter.setStrategy(new SelectionSortStrategy());
            }

            List<Employee> workingList = sampleData(baseData, 15, new Random(42));
            System.out.println("\n--- SEBELUM DIURUTKAN ---");
            workingList.forEach(System.out::println);

            SortResult result = sorter.executeSort(workingList);

            System.out.println("\n--- SETELAH DIURUTKAN (" + result.getAlgorithmName() + ") ---");
            workingList.forEach(System.out::println);
            System.out.printf("\nWaktu Eksekusi  : %.4f ms\n", result.getExecutionTimeMs());
            System.out.printf("Jumlah Banding  : %d kali\n", result.getComparisons());

        } else {
            runBenchmark(baseData);
        }
        scanner.close();
    }

    private static void runBenchmark(List<Employee> baseData) {
        int[] sizes = {100, 250, 400, 600, 800, 1000};
        Random rand = new Random(123);

        System.out.println("\nSize,Algorithm,Scenario,TimeMs,Comparisons");

        for (int n : sizes) {
            List<Employee> avgData = sampleData(baseData, n, rand);

            // Best Case untuk Quick Sort: data acak yang sudah terdistribusi seimbang (atau kita simulasikan median-balanced)
            List<Employee> sortedData = new ArrayList<>(avgData);
            new QuickSortStrategy().sortByDepartment(sortedData); // disiapkan untuk skenario terurut

            // Uji Selection Sort & Quick Sort pada 3 skenario
            SortStrategy[] strategies = {new SelectionSortStrategy(), new QuickSortStrategy()};
            for (SortStrategy strategy : strategies) {
                HRISSorter sorter = new HRISSorter(strategy);

                // 1. Average Case (Data Acak)
                List<Employee> copyAvg = new ArrayList<>(avgData);
                SortResult resAvg = sorter.executeSort(copyAvg);
                printCsv(n, strategy.getName(), "Average", resAvg);

                // 2. Worst Case (Untuk Quick Sort: Data Sudah Terurut Menaik -> pivot selalu ekstrem)
                List<Employee> copyWorst = new ArrayList<>(sortedData);
                SortResult resWorst = sorter.executeSort(copyWorst);
                printCsv(n, strategy.getName(), "Worst (Sorted)", resWorst);

                // 3. Best Case (Untuk Quick Sort: Urutan yang membuat partisi mendekati tengah)
                List<Employee> copyBest = buildBalancedOrder(sortedData);
                SortResult resBest = sorter.executeSort(copyBest);
                printCsv(n, strategy.getName(), "Best", resBest);
            }
        }
    }

    private static void printCsv(int n, String algo, String scenario, SortResult res) {
        String shortName = algo.startsWith("Selection") ? "SelectionSort" : "QuickSort";
        System.out.printf(Locale.US, "%d,%s,%s,%.4f,%d\n",
                n, shortName, scenario, res.getExecutionTimeMs(), res.getComparisons());
    }

    // Membangun urutan elemen agar elemen terakhir (pivot) selalu mendekati median
    private static List<Employee> buildBalancedOrder(List<Employee> sorted) {
        List<Employee> result = new ArrayList<>(sorted.size());
        fillBalanced(sorted, 0, sorted.size() - 1, result);
        return result;
    }

    private static void fillBalanced(List<Employee> sorted, int low, int high, List<Employee> out) {
        if (low > high) return;
        int mid = (low + high) / 2;
        fillBalanced(sorted, low, mid - 1, out);
        fillBalanced(sorted, mid + 1, high, out);
        out.add(sorted.get(mid)); // ditaruh di akhir sebagai pivot optimal
    }

    private static List<Employee> sampleData(List<Employee> source, int targetSize, Random rand) {
        List<Employee> result = new ArrayList<>(targetSize);
        for (int i = 0; i < targetSize; i++) {
            result.add(source.get(rand.nextInt(source.size())));
        }
        return result;
    }

    private static List<Employee> loadDatasetOrGenerate(String filePath) {
        List<Employee> list = new ArrayList<>();
        File file = new File(filePath);
        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String header = br.readLine(); // skip header
                String line;
                while ((line = br.readLine()) != null) {
                    String[] cols = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);
                    // Sesuaikan indeks kolom dengan CSV Employee/HR Dataset Anda
                    if (cols.length >= 3) {
                        list.add(new Employee(cols[0].trim(), cols[1].trim(), cols[2].trim()));
                    }
                }
            } catch (IOException e) {
                System.err.println("Gagal membaca file CSV: " + e.getMessage());
            }
        }
        if (list.isEmpty()) {
            // Fallback sampling data realistis ala Employee/HR Dataset (Kaggle)
            String[] depts = {"IT/IS", "Production", "Sales", "Software Engineering",
                              "Admin Offices", "Executive Office", "Finance", "Human Resources"};
            String[] titles = {"Software Engineer", "Production Technician", "Sales Rep",
                               "Data Analyst", "IT Support", "HR Specialist", "Manager"};
            String[] sups = {"John Smith", "Jane Doe", "Michael Brown", "Sarah Connor", "Alex Rivera"};
            Random r = new Random(99);
            for (int i = 0; i < 1000; i++) {
                list.add(new Employee(
                        depts[r.nextInt(depts.length)],
                        titles[r.nextInt(titles.length)],
                        sups[r.nextInt(sups.length)]
                ));
            }
        }
        return list;
    }
}
