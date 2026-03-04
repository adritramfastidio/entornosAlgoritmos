public class Hyperpar {
    private long num;

    public Hyperpar(long num) {
        this.num = num;
    }

    public boolean esHyperpar() {
        boolean res = true;
        String numS = (String.valueOf(num));
        int[] arrayNums = new int[numS.length()];
        for (int i = 0; i < arrayNums.length; i++) {
            arrayNums[i] = (int)numS.charAt(i);
        }
        for (int i = 0; i < arrayNums.length; i++) {
            if ((arrayNums[i] % 2) != 0) {
                res = false;
            }
        }
        return res;
    }
}
