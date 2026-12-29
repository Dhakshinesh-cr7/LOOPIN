
public interface MemberRepository {
    boolean add(Member member);
    Member findById(int memberId);
    Member[] findAll();
    boolean remove(int memberId);
    int getCount();
}
