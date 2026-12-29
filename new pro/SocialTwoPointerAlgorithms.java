
public class SocialTwoPointerAlgorithms {
    public boolean checkSubsequence(String key, String text) {
        key = key.toLowerCase(); text = text.toLowerCase();
        int i = 0, j = 0;
        while (i < key.length() && j < text.length()) {
            if (key.charAt(i) == text.charAt(j)) i++;
            j++;
        }
        return i == key.length();
    }

    public int[] mergeSortedArrays(int[] a, int[] b) {
        int[] out = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) out[k++] = a[i] <= b[j] ? a[i++] : b[j++];
        while (i < a.length) out[k++] = a[i++];
        while (j < b.length) out[k++] = b[j++];
        return out;
    }

    public int[] findCommonElements(int[] a, int[] b) {
        int[] out = new int[Math.min(a.length, b.length)];
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            if (a[i] == b[j]) { if (k == 0 || out[k - 1] != a[i]) out[k++] = a[i]; i++; j++; }
            else if (a[i] < b[j]) i++; else j++;
        }
        return trim(out, k);
    }

    // Result rows: [0] common, [1] only in A, [2] only in B.
    public int[][] compareArrays(int[] a, int[] b) {
        int[] both = new int[Math.min(a.length, b.length)];
        int[] onlyA = new int[a.length]; int[] onlyB = new int[b.length];
        int i = 0, j = 0, x = 0, y = 0, z = 0;
        while (i < a.length && j < b.length) {
            if (a[i] == b[j]) { both[x++] = a[i]; i++; j++; }
            else if (a[i] < b[j]) onlyA[y++] = a[i++];
            else onlyB[z++] = b[j++];
        }
        while (i < a.length) onlyA[y++] = a[i++];
        while (j < b.length) onlyB[z++] = b[j++];
        return new int[][] { trim(both, x), trim(onlyA, y), trim(onlyB, z) };
    }

    public Member[][] findThreeSum(Member[] members, int target) {
        Member[] a = sortedCopy(members);
        Member[][] result = new Member[ Math.max(1, a.length * a.length) ][3];
        int count = 0;
        for (int i = 0; i < a.length - 2; i++) {
            if (i > 0 && a[i].getActivityScore() == a[i - 1].getActivityScore()) continue;
            int left = i + 1, right = a.length - 1;
            while (left < right) {
                int sum = a[i].getActivityScore() + a[left].getActivityScore() + a[right].getActivityScore();
                if (sum == target) {
                    result[count++] = new Member[] { a[i], a[left], a[right] };
                    int lv = a[left].getActivityScore(), rv = a[right].getActivityScore();
                    while (left < right && a[left].getActivityScore() == lv) left++;
                    while (left < right && a[right].getActivityScore() == rv) right--;
                } else if (sum < target) left++; else right--;
            }
        }
        return trimMembers(result, count);
    }

    public Member[][] findPairsWithSum(Member[] members, int target) {
        Member[] a = sortedCopy(members);
        Member[][] result = new Member[Math.max(1, a.length)][2];
        int left = 0, right = a.length - 1, count = 0;
        while (left < right) {
            int sum = a[left].getActivityScore() + a[right].getActivityScore();
            if (sum == target) {
                result[count++] = new Member[] { a[left], a[right] };
                int lv = a[left].getActivityScore(), rv = a[right].getActivityScore();
                while (left < right && a[left].getActivityScore() == lv) left++;
                while (left < right && a[right].getActivityScore() == rv) right--;
            } else if (sum < target) left++; else right--;
        }
        return trimMembers(result, count);
    }

    public Member[][] findPairsWithDifference(Member[] members, int target) {
        Member[] a = sortedCopy(members);
        Member[][] result = new Member[Math.max(1, a.length)][2];
        int i = 0, j = 1, count = 0;
        while (i < a.length && j < a.length) {
            if (i == j) { j++; continue; }
            int diff = a[j].getActivityScore() - a[i].getActivityScore();
            if (diff == target) {
                result[count++] = new Member[] { a[i], a[j] };
                int lv = a[i].getActivityScore(), rv = a[j].getActivityScore();
                while (i < a.length && a[i].getActivityScore() == lv) i++;
                while (j < a.length && a[j].getActivityScore() == rv) j++;
            } else if (diff < target) j++; else i++;
        }
        return trimMembers(result, count);
    }

    private Member[] sortedCopy(Member[] source) {
        Member[] a = new Member[source.length];
        for (int i = 0; i < source.length; i++) a[i] = source[i];
        // Insertion sort keeps each Member linked to their own score and details.
        for (int i = 1; i < a.length; i++) {
            Member current = a[i]; int j = i - 1;
            while (j >= 0 && a[j].getActivityScore() > current.getActivityScore()) { a[j + 1] = a[j]; j--; }
            a[j + 1] = current;
        }
        return a;
    }

    private int[] trim(int[] a, int size) {
        int[] out = new int[size]; for (int i = 0; i < size; i++) out[i] = a[i]; return out;
    }
    private Member[][] trimMembers(Member[][] a, int size) {
        Member[][] out = new Member[size][]; for (int i = 0; i < size; i++) out[i] = a[i]; return out;
    }
}
