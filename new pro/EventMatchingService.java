
public class EventMatchingService {
    private final SocialTwoPointerAlgorithms algorithms;
    private final MemberService memberService;
    public EventMatchingService(SocialTwoPointerAlgorithms algorithms, MemberService memberService) {
        this.algorithms = algorithms; this.memberService = memberService;
    }
    public boolean checkInterestSubsequence(String key, String tagline) { return algorithms.checkSubsequence(key, tagline); }
    public int[] mergeAttendeeLists(int[] a, int[] b) { return algorithms.mergeSortedArrays(a, b); }
    public int[] findCommonMembers(int[] a, int[] b) { return algorithms.findCommonElements(a, b); }
    public int[][] compareEventAttendees(int[] a, int[] b) { return algorithms.compareArrays(a, b); }
    public Member[][] findThreeMembersByActivityScore(int target) { return algorithms.findThreeSum(memberService.getAllMembers(), target); }
    public Member[][] findMemberPairsByActivityScore(int target) { return algorithms.findPairsWithSum(memberService.getAllMembers(), target); }
    public Member[][] findMembersByActivityDifference(int target) { return algorithms.findPairsWithDifference(memberService.getAllMembers(), target); }
}
