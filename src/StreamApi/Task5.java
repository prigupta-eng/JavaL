package StreamApi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//Given a List of Account object with status and balance fields calculate the total balance or only active account
public class Task5 {
    static void main() {
        record Account(String status, int balance){}
        List<Account> accountList = Arrays.asList(
                 new Account("active", 2000),
                 new Account("inactive", 500),
                 new Account("active", 1500),
                 new Account("inactive", 800));

        Integer active = accountList.stream()
                .filter(account -> account.status().equals("active"))
                .collect(Collectors.summingInt(Account::balance));
        System.out.println(active);
    }
}
