package com.example.student_registercourse;
import jakarta.persistence.*;

public class SinhVienDangKyApp {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("StudentRegisterCoursePU");
        EntityManager em = emf.createEntityManager();

        DangKyHocPhanService service = new DangKyHocPhanService(em);
        service.khoiTaoDuLieu();
        service.inDanhSachDangKy();

        em.close();
        emf.close();
    }
}