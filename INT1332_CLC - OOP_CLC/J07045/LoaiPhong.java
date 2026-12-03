import java.io.*;
import java.util.*;

public class LoaiPhong implements Comparable<LoaiPhong> {
    char kyHieu;
    String ten;
    int donGia;
    double phiPhucVu;

    public LoaiPhong(String line) {
        String[] p = line.trim().split("\\s+");
        kyHieu = p[0].charAt(0);
        ten = p[1];
        donGia = Integer.parseInt(p[2]);
        phiPhucVu = Double.parseDouble(p[3]);
    }

    public int compareTo(LoaiPhong o) {
        return this.ten.compareTo(o.ten);
    }

    public String toString() {
        String dg = String.valueOf(donGia);
        String ppv = phiPhucVu == (int) phiPhucVu ? String.valueOf((int) phiPhucVu) : String.valueOf(phiPhucVu);
        return kyHieu + " " + ten + " " + dg + " " + ppv;
    }
}
