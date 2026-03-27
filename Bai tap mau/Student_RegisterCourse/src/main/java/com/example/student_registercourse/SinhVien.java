
package com.example.student_registercourse;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class SinhVien {

    @Id
    private String maSV;
    private String hoTen;

    @ManyToMany   
    @JoinTable(   
        name = "SinhVien_HocPhan",
        joinColumns = @JoinColumn(name = "maSV"), 
        inverseJoinColumns = @JoinColumn(name = "maHP")
    )
    private Set<HocPhan> hocPhans = new HashSet<>();

    public SinhVien() {}

    public SinhVien(String maSV, String hoTen) {
        this.maSV = maSV;
        this.hoTen = hoTen;
    }

    public String getMaSV() { return maSV; }
    public void setMaSV(String maSV) { this.maSV = maSV; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public Set<HocPhan> getHocPhans() { return hocPhans; }
    public void themHocPhan(HocPhan hp) { hocPhans.add(hp); }
}

