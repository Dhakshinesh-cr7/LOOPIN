import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InMemoryMemberRepository memberRepository = new InMemoryMemberRepository();
        InMemoryEventRepository eventRepository = new InMemoryEventRepository();
        MemberService memberService = new MemberService(memberRepository);
        SocialTwoPointerAlgorithms algorithms = new SocialTwoPointerAlgorithms();
        EventMatchingService matchingService = new EventMatchingService(algorithms, memberService);
        Scanner scanner = new Scanner(System.in);
        SocialController controller = new SocialController(memberService, matchingService, scanner);
        controller.start();
        scanner.close();
    }
}
