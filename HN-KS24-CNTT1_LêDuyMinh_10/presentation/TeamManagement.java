package presentation;

import business.TeamBusiness;
import entity.Team;

import java.util.List;
import java.util.Scanner;

public class TeamManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TeamBusiness service = TeamBusiness.getInstance();

        while (true) {
            System.out.println("===== MENU =====");
            System.out.println("1. Hiển thị");
            System.out.println("2. Thêm");
            System.out.println("3. Cập nhật");
            System.out.println("4. Xóa");
            System.out.println("5. Tìm kiếm");
            System.out.println("6. Ứng viên vô địch");
            System.out.println("7. Sắp xếp");
            System.out.println("8. Thoát");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    service.displayAll();
                    break;

                case 2:
                    Team t = new Team();
                    t.inputData(sc);
                    service.addTeam(t);
                    break;

                case 3:
                    System.out.print("Nhập ID cần sửa: ");
                    service.updateTeam(sc.nextLine(), sc);
                    break;

                case 4:
                    System.out.print("Nhập ID cần xóa: ");
                    service.deleteTeam(sc.nextLine());
                    break;

                case 5:
                    System.out.print("Nhập tên cần tìm: ");
                    List<Team> list = service.searchByName(sc.nextLine());
                    list.forEach(Team::displayData);
                    break;

                case 6:
                    service.findChampions().forEach(Team::displayData);
                    break;

                case 7:
                    service.sortByWeightDesc().forEach(Team::displayData);
                    break;

                case 8:
                    System.exit(0);
            }
        }
    }
}
