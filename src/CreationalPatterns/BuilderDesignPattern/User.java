package CreationalPatterns.BuilderDesignPattern;

public class User {
    private final String name;
    private final String id;
    private final String email;

    User(UserBuilder builder){
        this.name = builder.name;
        this.email = builder.email;
        this.id = builder.id;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }
    @Override
    public String toString() {
        return this.name+ " : "+ this.email+ " : "+ this.id;
    }

    static class UserBuilder{
        private String name;
        private String id;
        private String email;

        UserBuilder(){

        }
        public UserBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public UserBuilder setId(String id) {
            this.id = id;
            return this;
        }

        public UserBuilder setEmail(String email) {
            this.email = email;
            return this;
        }
        public User build(){
            User user = new User(this);
            return user;
        }
    }
}
