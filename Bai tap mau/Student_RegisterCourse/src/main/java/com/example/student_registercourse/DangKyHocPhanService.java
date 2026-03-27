package com.example.student_registercourse;
import jakarta.persistence.*;
import java.util.List;

public class DangKyHocPhanService {

    private EntityManager em;

    public DangKyHocPhanService(EntityManager em) {
        this.em = em;
    }

    public void khoiTaoDuLieu() {
        em.getTransaction().begin();

        SinhVien sv1 = new SinhVien("SV001", "Nguyen Van A");
        HocPhan hp1 = new HocPhan("HP001", "Cau truc du lieu");
        HocPhan hp2 = new HocPhan("HP002", "Lap trinh Java");

        sv1.themHocPhan(hp1);
        sv1.themHocPhan(hp2);

        em.persist(hp1);
        em.persist(hp2);
        em.persist(sv1);

        em.getTransaction().commit();
    }

    public void inDanhSachDangKy() {
        List<SinhVien> ds = em.createQuery("SELECT s FROM SinhVien s", SinhVien.class).getResultList();
        for (SinhVien sv : ds) {
            System.out.println("Danh sach hoc phan cua sinh vien " + sv.getHoTen() + ":");
            for (HocPhan hp : sv.getHocPhans()) {
                System.out.println("- " + hp.getTenHP());
            }
        }
    }
}