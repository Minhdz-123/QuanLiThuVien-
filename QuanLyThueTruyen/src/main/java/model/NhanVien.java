// Nguồn: com/ptit/quanlythuetruyen/model/NhanVien.java
package model;

public class NhanVien {
    private int id;
    private String ten;
    private String chucVu;
    private String userName;
    private String password;

    // Constructors
    public NhanVien() {}

    public NhanVien(String ten, String chucVu, String userName, String password) {
        this.ten = ten;
        this.chucVu = chucVu;
        this.userName = userName;
        this.password = password;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTen() { return ten; }
    public void setTen(String ten) { this.ten = ten; }
    public String getChucVu() { return chucVu; }
    public void setChucVu(String chucVu) { this.chucVu = chucVu; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}