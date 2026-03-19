package business;

import entity.Team;

import java.util.*;
import java.util.stream.Collectors;

public class TeamBusiness {
    private static TeamBusiness instance;
    private List<Team> teamList;

    private TeamBusiness() {
        teamList = new ArrayList<>();
    }

    public static TeamBusiness getInstance() {
        if (instance == null) {
            instance = new TeamBusiness();
        }
        return instance;
    }

    // Hiển thị
    public void displayAll() {
        if (teamList.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        System.out.printf("%-10s %-20s %-10s %-10s\n",
                "ID", "Name", "Members", "Weight");

        teamList.forEach(Team::displayData);
    }

    // Thêm
    public void addTeam(Team team) {
        boolean exists = teamList.stream()
                .anyMatch(t -> t.getTeamId().equals(team.getTeamId()));

        if (exists) {
            System.out.println("Mã đội đã tồn tại!");
        } else {
            teamList.add(team);
            System.out.println("Thêm thành công!");
        }
    }

    // Cập nhật
    public void updateTeam(String id, Scanner sc) {
        Optional<Team> opt = teamList.stream()
                .filter(t -> t.getTeamId().equals(id))
                .findFirst();

        if (opt.isPresent()) {
            Team t = opt.get();

            System.out.print("Nhập tên mới: ");
            t.setTeamName(sc.nextLine());

            System.out.print("Nhập số thành viên: ");
            t.setMemberCount(Integer.parseInt(sc.nextLine()));

            System.out.print("Nhập cân nặng TB: ");
            t.setAverageWeight(Double.parseDouble(sc.nextLine()));

        } else {
            System.out.println("Không tìm thấy!");
        }
    }

    // Xóa
    public void deleteTeam(String id) {
        boolean removed = teamList.removeIf(t -> t.getTeamId().equals(id));
        if (!removed) {
            System.out.println("Không tồn tại!");
        }
    }

    // Tìm kiếm
    public List<Team> searchByName(String name) {
        return teamList.stream()
                .filter(t -> t.getTeamName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Sắp xếp
    public List<Team> sortByWeightDesc() {
        return teamList.stream()
                .sorted((a, b) -> Double.compare(b.getAverageWeight(), a.getAverageWeight()))
                .collect(Collectors.toList());
    }

    // Lọc ứng viên vô địch
    public List<Team> findChampions() {
        return teamList.stream()
                .filter(t -> t.getAverageWeight() >= 60)
                .collect(Collectors.toList());
    }
}
