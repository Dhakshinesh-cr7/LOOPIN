
public class Member {
    private final int memberId;
    private String username;
    private String interestTagline;
    private int activityScore;

    public Member(int memberId, String username, String interestTagline, int activityScore) {
        this.memberId = memberId;
        this.username = username;
        this.interestTagline = interestTagline;
        this.activityScore = activityScore;
    }

    public int getMemberId() { return memberId; }
    public String getUsername() { return username; }
    public String getInterestTagline() { return interestTagline; }
    public int getActivityScore() { return activityScore; }
    public void setUsername(String username) { this.username = username; }
    public void setInterestTagline(String interestTagline) { this.interestTagline = interestTagline; }
    public void setActivityScore(int activityScore) { this.activityScore = activityScore; }

    @Override
    public String toString() {
        return String.format("%-8d %-18s %-24s %-5d", memberId, username, interestTagline, activityScore);
    }
}
