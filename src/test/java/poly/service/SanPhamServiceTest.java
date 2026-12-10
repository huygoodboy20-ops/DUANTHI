package poly.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import poly.model.SanPham;

class SanPhamServiceTest {
    private SanPhamService service;

    @BeforeEach
    void setUp() {
        service = new SanPhamService();
    }

    private SanPham taoSanPham(String ma, int soLuong) {
        return new SanPham(ma, "Sản phẩm " + ma, 12, 1000000f, soLuong, "Điện tử");
    }

    @Test
    void tc01_themSanPhamSoLuongMot() {
        SanPham sanPham = taoSanPham("SP01", 1);
        service.addSanPham(sanPham);

        assertEquals(1, service.getAll().size());
        assertEquals(sanPham, service.getAll().get(0));
    }

    @Test
    void tc02_themSanPhamSoLuong100() {
        SanPham sanPham = taoSanPham("SP02", 100);
        service.addSanPham(sanPham);

        assertEquals(1, service.getAll().size());
        assertEquals(100, service.getAll().get(0).getSoLuong());
    }

    @Test
    void tc03_themSanPhamSoLuong50() {
        SanPham sanPham = taoSanPham("SP03", 50);
        service.addSanPham(sanPham);

        assertEquals(1, service.getAll().size());
    }

    @Test
    void tc04_soLuongKhongHopLeLa0() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addSanPham(taoSanPham("SP04", 0)));
        assertEquals(0, service.getAll().size());
    }

    @Test
    void tc05_soLuongKhongHopLeLa101() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addSanPham(taoSanPham("SP05", 101)));
        assertEquals(0, service.getAll().size());
    }

    @Test
    void tc06_soLuongKhongHopLeLaAmMot() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addSanPham(taoSanPham("SP06", -1)));
        assertEquals(0, service.getAll().size());
    }

    @Test
    void tc07_maSanPhamTrungKhiSoLuongHopLe() {
        service.addSanPham(taoSanPham("SP01", 2));

        assertThrows(IllegalArgumentException.class,
                () -> service.addSanPham(taoSanPham("SP01", 99)));
        assertEquals(1, service.getAll().size());
    }

    @Test
    void tc08_haiMaSanPhamKhacNhau() {
        service.addSanPham(taoSanPham("SP01", 10));
        service.addSanPham(taoSanPham("SP02", 20));

        assertEquals(2, service.getAll().size());
        assertTrue(service.isMaTonTai("SP01"));
        assertTrue(service.isMaTonTai("SP02"));
    }

    @Test
    void tc09_maChuaTonTai() {
        assertFalse(service.isMaTonTai("SP01"));

        service.addSanPham(taoSanPham("SP01", 1));

        assertTrue(service.isMaTonTai("SP01"));
    }

    @Test
    void tc10_themMaTrungKhongLamTangDanhSach() {
        service.addSanPham(taoSanPham("SP01", 1));

        assertThrows(IllegalArgumentException.class,
                () -> service.addSanPham(taoSanPham("SP01", 100)));
        assertEquals(1, service.getAll().size());
    }
}
