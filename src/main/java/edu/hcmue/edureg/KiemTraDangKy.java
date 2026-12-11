package edu.hcmue.edureg;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

/**
 * Bài nhóm 8 – "Đường đua bao phủ". Kiểm tra một yêu cầu đăng ký học phần theo R04 của EduReg.
 * Lớp này CÓ CÀI SẴN LỖI. Nhiệm vụ: vẽ CFG cho kiemTra(), tính V(G), viết kiểm thử JUnit 5
 * đạt bao phủ nhánh cao nhất và tìm các lỗi.
 *
 * Quy tắc (R04): tổng tín chỉ sau đăng ký tối đa 25; sinh viên học lực yếu (ĐTB tích lũy hệ 4 DƯỚI 2,0)
 * tối đa 14; phải đạt mọi học phần tiên quyết; không trùng lịch (cùng thứ, khoảng tiết giao nhau);
 * lớp còn chỗ (số đã đăng ký < sĩ số tối đa); trong thời gian mở đăng ký (tính cả thời điểm bắt đầu
 * và kết thúc). Nhiều vi phạm: báo theo thứ tự thời gian → tiên quyết → trùng lịch → sĩ số → tín chỉ.
 */
public class KiemTraDangKy {

    public enum KetQua { THANH_CONG, NGOAI_THOI_GIAN, CHUA_DAT_TIEN_QUYET, TRUNG_LICH, HET_CHO, VUOT_TIN_CHI }

    /** Lớp học phần: thứ 2–8, tiết 1–12. */
    public record LopHocPhan(String ma, int tinChi, Set<String> tienQuyet,
                             int thu, int tietBatDau, int tietKetThuc, int siSoToiDa, int daDangKy) { }

    /** Sinh viên: ĐTB tích lũy hệ 4, các học phần đã đạt, các lớp đã đăng ký trong học kỳ. */
    public record SinhVien(String mssv, double dtbTichLuy, Set<String> daDat, List<LopHocPhan> daDangKy) { }

    public static final int TIN_CHI_TOI_DA = 25;
    public static final int TIN_CHI_TOI_DA_HOC_LUC_YEU = 14;
    public static final double NGUONG_HOC_LUC_YEU = 2.0;

    private final LocalDateTime batDau;
    private final LocalDateTime ketThuc;

    public KiemTraDangKy(LocalDateTime batDau, LocalDateTime ketThuc) {
        this.batDau = batDau;
        this.ketThuc = ketThuc;
    }

    public KetQua kiemTra(SinhVien sv, LopHocPhan lop, LocalDateTime thoiDiem) {
        if (thoiDiem.isBefore(batDau) || thoiDiem.isAfter(ketThuc)) {
            return KetQua.NGOAI_THOI_GIAN;
        }
        for (String hp : lop.tienQuyet()) {
            if (!sv.daDat().contains(hp)) {
                return KetQua.CHUA_DAT_TIEN_QUYET;
            }
        }
        for (LopHocPhan daCo : sv.daDangKy()) {
            if (trungLich(daCo, lop)) {
                return KetQua.TRUNG_LICH;
            }
        }
        if (lop.daDangKy() > lop.siSoToiDa()) {
            return KetQua.HET_CHO;
        }
        int tong = lop.tinChi();
        for (LopHocPhan daCo : sv.daDangKy()) {
            tong += daCo.tinChi();
        }
        int toiDa = sv.dtbTichLuy() <= NGUONG_HOC_LUC_YEU ? TIN_CHI_TOI_DA_HOC_LUC_YEU : TIN_CHI_TOI_DA;
        if (tong > toiDa) {
            return KetQua.VUOT_TIN_CHI;
        }
        return KetQua.THANH_CONG;
    }

    static boolean trungLich(LopHocPhan a, LopHocPhan b) {
        if (a.thu() != b.thu()) {
            return false;
        }
        return a.tietBatDau() < b.tietKetThuc() && b.tietBatDau() < a.tietKetThuc();
    }
}
