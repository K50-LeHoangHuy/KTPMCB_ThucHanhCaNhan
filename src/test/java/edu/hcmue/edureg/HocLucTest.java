
package edu.hcmue.edureg;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HocLucTest {

    @ParameterizedTest
    @CsvSource({
        // Bien 0
        "-0.01, 'Không hợp lệ'",
        "0.0, Yếu",
        "0.01, Yếu",

        // Bien 2.0
        "1.99, Yếu",
        "2.0, 'Trung bình'",
        "2.01, 'Trung bình'",

        // Bien 2.5
        "2.49, 'Trung bình'",
        "2.5, Khá",
        "2.51, Khá",

        // Bien 3.2
        "3.19, Khá",
        "3.2, Giỏi",
        "3.21, Giỏi",

        // Bien 3.6
        "3.59, Giỏi",
        "3.6, 'Xuất sắc'",
        "3.61, 'Xuất sắc'",

        // Bien 4
        "3.99, 'Xuất sắc'",
        "4.0, 'Xuất sắc'",
        "4.01, 'Không hợp lệ'"
    })
    void kiemTraXepLoaiHocLuc(double diem, String mongDoi) {

        // Arrange
        // Chuan bi diem va ket qua mong doi.

        // Act
        String thucTe = HocLuc.xepLoaiHocLuc(diem);

        // Assert
        assertEquals(mongDoi, thucTe);
    }
}
