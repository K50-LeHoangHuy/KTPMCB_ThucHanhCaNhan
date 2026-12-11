package edu.hcmue.edureg;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static edu.hcmue.edureg.KiemTraDangKy.KetQua.*;
import edu.hcmue.edureg.KiemTraDangKy.LopHocPhan;
import edu.hcmue.edureg.KiemTraDangKy.SinhVien;

/** Ket qua mong doi theo R04. Ban goc co loi nen 3 test phai that bai. */
class KiemTraDangKyTest {
    private static final LocalDateTime BAT_DAU = LocalDateTime.of(2026, 12, 8, 8, 0);
    private static final LocalDateTime KET_THUC = LocalDateTime.of(2026, 12, 10, 17, 0);
    private static final LocalDateTime GIUA = BAT_DAU.plusHours(1);
    private final KiemTraDangKy boKiemTra = new KiemTraDangKy(BAT_DAU, KET_THUC);

    private static LopHocPhan lop(String ma, int tc, int thu, int tu, int den,
                                  int daDangKy, Set<String> tienQuyet) {
        return new LopHocPhan(ma, tc, tienQuyet, thu, tu, den, 40, daDangKy);
    }
    private static LopHocPhan lopMoi() {
        return lop("MOI", 3, 2, 4, 6, 20, Set.of());
    }
    private static SinhVien sv(double dtb, Set<String> daDat, LopHocPhan... daDangKy) {
        return new SinhVien("SV01", dtb, daDat, List.of(daDangKy));
    }
    private static SinhVien svCoTinChi(double dtb, int tc) {
        return sv(dtb, Set.of(), lop("CU", tc, 3, 1, 3, 20, Set.of()));
    }

    @Test void TC01_truocThoiGianMo() {
        assertEquals(NGOAI_THOI_GIAN, boKiemTra.kiemTra(sv(3.0, Set.of()), lopMoi(), BAT_DAU.minusSeconds(1)));
    }
    @Test void TC02_sauThoiGianDong() {
        assertEquals(NGOAI_THOI_GIAN, boKiemTra.kiemTra(sv(3.0, Set.of()), lopMoi(), KET_THUC.plusSeconds(1)));
    }
    @Test void TC03_chuaDatTienQuyet() {
        LopHocPhan moi = lop("MOI", 3, 2, 4, 6, 20, Set.of("CS101"));
        assertEquals(CHUA_DAT_TIEN_QUYET, boKiemTra.kiemTra(sv(3.0, Set.of()), moi, GIUA));
    }
    @Test void TC04_trungLichGiaoNhau() {
        SinhVien s = sv(3.0, Set.of(), lop("CU", 3, 2, 3, 5, 20, Set.of()));
        assertEquals(TRUNG_LICH, boKiemTra.kiemTra(s, lopMoi(), GIUA));
    }
    @Test void TC05_siSoVuotToiDa() {
        LopHocPhan moi = lop("MOI", 3, 2, 4, 6, 41, Set.of());
        assertEquals(HET_CHO, boKiemTra.kiemTra(sv(3.0, Set.of()), moi, GIUA));
    }
    @Test void TC06_LOI_siSoVuaDay() {
        LopHocPhan moi = lop("MOI", 3, 2, 1, 3, 40, Set.of("CS101"));
        SinhVien s = sv(3.0, Set.of("CS101"), lop("CU", 22, 2, 7, 9, 20, Set.of()));
        assertEquals(HET_CHO, boKiemTra.kiemTra(s, moi, BAT_DAU));
    }
    @Test void TC07_LOI_dtbDung2_tong15() {
        assertEquals(THANH_CONG, boKiemTra.kiemTra(svCoTinChi(2.0, 12), lopMoi(), KET_THUC));
    }
    @Test void TC08_LOI_chungTietBien() {
        SinhVien s = sv(3.0, Set.of(), lop("CU", 3, 2, 2, 4, 20, Set.of()));
        assertEquals(TRUNG_LICH, boKiemTra.kiemTra(s, lopMoi(), GIUA));
    }
}
