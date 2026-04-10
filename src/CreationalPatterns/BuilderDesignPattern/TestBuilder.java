package CreationalPatterns.BuilderDesignPattern;

import java.util.function.Function;

public class TestBuilder {
    static void main() {
        User user = new User.UserBuilder()
                    .setName("Priyanshu")
                    .setId("1011")
                    .setEmail("priyanshu1234@gmail.com").build();
        System.out.println(user);

    }
}
