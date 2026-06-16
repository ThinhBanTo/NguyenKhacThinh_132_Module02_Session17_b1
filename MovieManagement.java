package Session17.b1;

import java.sql.*;

public class MovieManagement {
    // Ép JDBC trỏ thẳng vào schema module02s17b01
    private static final String URL = "jdbc:postgresql://localhost:5432/m02s17b01";
    private static final String USER = "postgres";
    private static final String PASSWORD = "your_password"; // Giấu mật khẩu khi push lên Git

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void addMovie(String title, String director, int year) {
        String sql = "call add_movie(?, ?, ?)";
        try (Connection conn = getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, title);
            cstmt.setString(2, director);
            cstmt.setInt(3, year);
            cstmt.execute();
            System.out.println("Thêm phim thành công!");

        } catch (SQLException e) {
            System.out.println("Lỗi thao tác CSDL: " + e.getMessage());
        }
    }

    public void listMovies() {
        // Sử dụng SELECT * FROM cho Function trả về bảng trong PostgreSQL
        String sql = "SELECT * FROM list_movies()";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("\n--- DANH SÁCH PHIM ---");
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("ID: %d | Tiêu đề: %s | Đạo diễn: %s | Năm: %d\n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("director"),
                        rs.getInt("year"));
            }
            if (!hasData) {
                System.out.println("Danh sách phim trống.");
            }

        } catch (SQLException e) {
            System.out.println("Lỗi thao tác CSDL: " + e.getMessage());
        }
    }

    public void updateMovie(int id, String title, String director, int year) {
        String sql = "call update_movie(?, ?, ?, ?)";
        try (Connection conn = getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setInt(1, id);
            cstmt.setString(2, title);
            cstmt.setString(3, director);
            cstmt.setInt(4, year);
            cstmt.execute();
            System.out.println("Cập nhật phim thành công!");

        } catch (SQLException e) {
            System.out.println("Lỗi thao tác CSDL: " + e.getMessage());
        }
    }

    public void deleteMovie(int id) {
        String sql = "call delete_movie(?)";
        try (Connection conn = getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setInt(1, id);
            cstmt.execute();
            System.out.println("Xóa phim thành công!");

        } catch (SQLException e) {
            System.out.println("Lỗi thao tác CSDL: " + e.getMessage());
        }
    }
}