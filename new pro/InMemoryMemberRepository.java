
public class InMemoryMemberRepository implements MemberRepository {
    private Member[] members = new Member[10];
    private int size;

    public boolean add(Member member) {
        if (findById(member.getMemberId()) != null) return false;
        if (size == members.length) grow();
        members[size++] = member;
        return true;
    }

    private void grow() {
        Member[] bigger = new Member[members.length * 2];
        for (int i = 0; i < size; i++) bigger[i] = members[i];
        members = bigger;
    }

    public Member findById(int id) {
        for (int i = 0; i < size; i++) if (members[i].getMemberId() == id) return members[i];
        return null;
    }

    public Member[] findAll() {
        Member[] copy = new Member[size];
        for (int i = 0; i < size; i++) copy[i] = members[i];
        return copy;
    }

    public boolean remove(int id) {
        for (int i = 0; i < size; i++) {
            if (members[i].getMemberId() == id) {
                for (int j = i; j < size - 1; j++) members[j] = members[j + 1];
                members[--size] = null;
                return true;
            }
        }
        return false;
    }

    public int getCount() { return size; }
}
