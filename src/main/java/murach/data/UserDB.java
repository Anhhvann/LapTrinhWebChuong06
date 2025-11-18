package murach.data;

import java.util.ArrayList;
import java.util.List;
import murach.business.User;

public class UserDB {

    // Bộ nhớ tạm đóng vai trò như database
    private static List<User> users = new ArrayList<>();

    public static boolean insert(User user) {
        if (user != null && user.isValid()) {
            // Kiểm tra xem email đã tồn tại chưa
            if (selectByEmail(user.getEmail()) != null) {
                System.out.println("Email đã tồn tại: " + user.getEmail());
                return false;
            }
            users.add(user);
            System.out.println("✅ Đã thêm user: " + user.getEmail());
            return true;
        }
        return false;
    }

    /**
     * Lấy tất cả users
     * @return List<User> toàn bộ danh sách users
     */
    public static List<User> selectAll() {
        return new ArrayList<>(users);
    }

    /**
     * Tìm user theo email
     * @param email Email của user cần tìm
     * @return User object nếu tìm thấy, null nếu không
     */
    public static User selectByEmail(String email) {
        if (email == null || email.isEmpty()) {
            return null;
        }
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                return u;
            }
        }
        return null;
    }

    /**
     * Cập nhật thông tin user
     * @param user User object với thông tin mới
     * @return true nếu cập nhật thành công
     */
    public static boolean update(User user) {
        if (user == null || !user.isValid()) {
            return false;
        }
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getEmail().equalsIgnoreCase(user.getEmail())) {
                users.set(i, user);
                System.out.println("✅ Đã cập nhật user: " + user.getEmail());
                return true;
            }
        }
        return false;
    }

    /**
     * Xóa user theo email
     * @param email Email của user cần xóa
     * @return true nếu xóa thành công
     */
    public static boolean delete(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        boolean removed = users.removeIf(u -> u.getEmail().equalsIgnoreCase(email));
        if (removed) {
            System.out.println("✅ Đã xóa user: " + email);
        }
        return removed;
    }
    
    /**
     * Lấy số lượng users
     * @return Số lượng users trong database
     */
    public static int getCount() {
        return users.size();
    }
    
    /**
     * Lấy danh sách users theo source (cách biết về chúng tôi)
     * @param source Nguồn (Search engine, Word of mouth, etc.)
     * @return List<User> users từ source đó
     */
    public static List<User> selectBySource(String source) {
        List<User> result = new ArrayList<>();
        for (User u : users) {
            if (u.getSource() != null && u.getSource().equals(source)) {
                result.add(u);
            }
        }
        return result;
    }
    
    /**
     * Lấy danh sách users quan tâm nhận thông báo
     * @return List<User> users có yêu cầu nhận thông báo
     */
    public static List<User> selectInterestedUsers() {
        List<User> result = new ArrayList<>();
        for (User u : users) {
            if (u.isInterestedInAnnouncements()) {
                result.add(u);
            }
        }
        return result;
    }
    
    /**
     * Xóa tất cả users (dùng để reset database)
     */
    public static void deleteAll() {
        users.clear();
        System.out.println("✅ Đã xóa tất cả users");
    }
    
    /**
     * In danh sách tất cả users
     */
    public static void printAll() {
        System.out.println("\n=== Danh sách tất cả users ===");
        if (users.isEmpty()) {
            System.out.println("Không có users");
        } else {
            for (int i = 0; i < users.size(); i++) {
                System.out.println((i + 1) + ". " + users.get(i).toString());
            }
        }
        System.out.println("===============================\n");
    }
}
