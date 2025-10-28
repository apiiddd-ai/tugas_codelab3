package Tugas2;

/**
 * Kelas User merepresentasikan data pengguna dalam sistem.
 * Setiap user memiliki nama pengguna, password, dan peran akses.
 */
public class User {
    private String username;
    private String password;
    private RoleAkses role;

    /**
     * Konstruktor untuk membuat objek User baru.
     * @param username nama pengguna
     * @param password kata sandi pengguna
     * @param role peran akses (admin atau user biasa)
     */
    public User(String username, String password, RoleAkses role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    /**
     * Mengambil nama pengguna.
     * @return username pengguna
     */
    public String getUsername() {
        return username;
    }

    /**
     * Memeriksa apakah password yang dimasukkan sesuai.
     * @param inputPassword password yang dimasukkan
     * @return true jika cocok, false jika tidak
     */
    public boolean checkPassword(String inputPassword) {
        return password.equals(inputPassword);
    }

    /**
     * Mengambil peran akses pengguna.
     * @return role pengguna
     */
    public RoleAkses getRole() {
        return role;
    }
}

