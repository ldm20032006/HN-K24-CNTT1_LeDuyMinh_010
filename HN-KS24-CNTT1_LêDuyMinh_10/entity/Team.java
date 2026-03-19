package entity;

import java.util.Scanner;

public class Team {
    private String teamId;
    private String teamName;
    private int memberCount;
    private double averageWeight;

    // Constructor
    public Team() {}

    public Team(String teamId, String teamName, int memberCount, double averageWeight) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.memberCount = memberCount;
        this.averageWeight = averageWeight;
    }

    // Getter/Setter
    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public int getMemberCount() {
        return memberCount;
    }

    public void setMemberCount(int memberCount) {
        this.memberCount = memberCount;
    }

    public double getAverageWeight() {
        return averageWeight;
    }

    public void setAverageWeight(double averageWeight) {
        this.averageWeight = averageWeight;
    }

    // Nhập dữ liệu
    public void inputData(Scanner sc) {
        System.out.print("Nhập mã đội: ");
        this.teamId = sc.nextLine();

        System.out.print("Nhập tên đội: ");
        this.teamName = sc.nextLine();

        // validate số lượng
        do {
            System.out.print("Nhập số thành viên (>=10): ");
            this.memberCount = Integer.parseInt(sc.nextLine());
        } while (this.memberCount < 10);

        // validate cân nặng
        do {
            System.out.print("Nhập cân nặng trung bình: ");
            this.averageWeight = Double.parseDouble(sc.nextLine());
        } while (this.averageWeight <= 0);
    }

    // Hiển thị
    public void displayData() {
        System.out.printf("%-10s %-20s %-10d %-10.2f\n",
                teamId, teamName, memberCount, averageWeight);
    }
}
