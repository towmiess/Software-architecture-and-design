package com.example.student_registercourse;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class HocPhan {

    @Id
    private String maHP;
    private String tenHP;

    @ManyToMany(mappedBy = "hocPhans")
    private Set<SinhVien> sinhViens = new HashSet<>();

    public HocPhan() {}

    public HocPhan(String maHP, String tenHP) {
        this.maHP = maHP;
        this.tenHP = tenHP;
    }

    public String getMaHP() { return maHP; }
    public void setMaHP(String maHP) { this.maHP = maHP; }

    public String getTenHP() { return tenHP; }
    public void setTenHP(String tenHP) { this.tenHP = tenHP; }

    public Set<SinhVien> getSinhViens() { return sinhViens; }
}