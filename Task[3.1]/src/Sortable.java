
abstract class Sortable {

    public abstract int compare(Sortable b);

    public static void shell_sort(Sortable[] s) {
        int n = s.length;

        // gap dimulai dari setengah panjang array
        for (int gap = n / 2; gap > 0; gap /= 2) {
            // insertion sort dengan gap
            for (int i = gap; i < n; i++) {
                Sortable temp = s[i];
                int j = i;

                // gunakan compare()
                while (j >= gap && s[j - gap].compare(temp) > 0) {
                    s[j] = s[j - gap];
                    j -= gap;
                }
                s[j] = temp;
            }
        }
    }

}
