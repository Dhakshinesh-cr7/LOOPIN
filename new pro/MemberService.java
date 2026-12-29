
public class MemberService {
    private final MemberRepository repository;
    public MemberService(MemberRepository repository) { this.repository = repository; }

    public boolean registerMember(Member member) {
        if (member == null || member.getMemberId() <= 0 || member.getUsername() == null || member.getUsername().trim().isEmpty()
                || member.getInterestTagline() == null || member.getInterestTagline().trim().isEmpty()
                || member.getActivityScore() < 0 || member.getActivityScore() > 100) return false;
        return repository.add(member);
    }
    public Member[] getAllMembers() { return repository.findAll(); }
    public Member getMemberById(int id) { return repository.findById(id); }
    public boolean removeMember(int id) { return repository.remove(id); }
    public boolean updateMember(int id, String name, String interest, int score) {
        Member m = repository.findById(id);
        if (m == null || name == null || name.trim().isEmpty() || interest == null || interest.trim().isEmpty() || score < 0 || score > 100) return false;
        m.setUsername(name); m.setInterestTagline(interest); m.setActivityScore(score); return true;
    }
}
