public class TestHocPhi {
    private static final double DON_GIA = 500_000;

    public static double tinhHocPhi(
            int soTinChi, boolean thucHanh, char dien) {

        if (soTinChi <= 0) {
            throw new IllegalArgumentException("Số tín chỉ phải dương");
        }

        double hocPhi = soTinChi * DON_GIA;

        if (thucHanh) {
            hocPhi = hocPhi * 1.2;
        }

        if (dien == 'A') {
            hocPhi = 0;
        } else if (dien == 'B') {
            hocPhi = hocPhi * 0.5;
        } else if (dien == 'C') {
            hocPhi = hocPhi * 0.7;
        }

        return hocPhi;
    }

    public static void main(String[] args) {
        String[] maCa = {"P1", "P2", "P3", "P4", "P5", "P6"};
        int[] soTinChi = {0, 3, 3, 3, 3, 3};
        boolean[] thucHanh = {false, false, true, false, false, false};
        char[] dien = {'N', 'N', 'N', 'A', 'B', 'C'};

        for (int i = 0; i < maCa.length; i++) {
            try {
                double ketQua = tinhHocPhi(
                        soTinChi[i], thucHanh[i], dien[i]);

                System.out.printf(
                        "%s: %.0f dong%n", maCa[i], ketQua);
            } catch (IllegalArgumentException e) {
                System.out.println(
                        maCa[i] + ": IllegalArgumentException - "
                        + e.getMessage());
            }
        }
    }
}