package CreationalPatterns.SingletonDesign;

public class TestS {
    static void main() {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();
        var s1t = s1.hashCode();
        var s2t = s2.hashCode();
        System.out.println(s2t);
        System.out.println(s1t);


    }
}
