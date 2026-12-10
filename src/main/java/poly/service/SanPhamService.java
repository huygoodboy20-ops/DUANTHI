package poly.service;

import poly.model.SanPham;

import java.util.ArrayList;

public class SanPhamService {
    private final ArrayList<SanPham> danhSachSanPham = new ArrayList<>();

    public void addSanPham(SanPham sanPham) {
        if (sanPham == null) {
            throw new IllegalArgumentException("Sản phẩm không được để trống");
        }

        int soLuong = sanPham.getSoLuong();
        if (soLuong < 1 || soLuong > 100) {
            throw new IllegalArgumentException("Số lượng phải nằm trong khoảng từ 1 đến 100");
        }

        if (isMaTonTai(sanPham.getMa())) {
            throw new IllegalArgumentException("Mã sản phẩm đã tồn tại");
        }

        danhSachSanPham.add(sanPham);
    }

    public ArrayList<SanPham> getAll() {
        return danhSachSanPham;
    }

    public boolean isMaTonTai(String ma) {
        if (ma == null) {
            return false;
        }

        for (SanPham sanPham : danhSachSanPham) {
            if (ma.equals(sanPham.getMa())) {
                return true;
            }
        }
        return false;
    }
}
