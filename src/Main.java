
import tasks.task1.Checker;
import tasks.task2.Reverser;
import tasks.task3.Person;
import tasks.task4.Account;
import tasks.task4.AccountService;
import tasks.task4.AccountServiceImpl;
import tasks.task4.User;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

/*
Write a program that reads an array of ints and checks if the array is sorted ascending (from smallest to largest number).
Input data format:
The first line contains the size of an array.
The second line contains elements of the array separated by spaces.
Output data format:
Only a single value: true or false.
Sample Input 1:
4
1 2 3 4
Sample Output 1:
True
Sample Input 2:
4
1 2 3 0
Sample Output 2:
false
 */
void taskOne(Scanner sc){
    int size =sc.nextInt();
    int[] array= new int[size];

    for(int i = 0;i<size;i++){
        array[i]=sc.nextInt();
    }

    Checker sorted = new Checker(size,array);
    System.out.println(sorted.isSorted());
}
/*
* Task 2 - Reverse String
Write 3 implementations (or more) for reversing a string.
Input:
String stringToRevers = "I'm going to go to school today morning."
Output:
".gninrom yadot loohcs ot og ot gniog m'I"
* */
void taskTwo(Scanner sc){
    String st = sc.nextLine();

    Reverser rv = new Reverser(st);

    System.out.println(rv.firstWay());
    System.out.println(rv.secondWay());
    System.out.println(rv.thirdWay());

}
/*
* Task 3 - Change identities
There is a class Person that has two fields: name and age. Your task is to implement the method changeIdentities. It should swap all information (age and name) between two persons p1 and p2.
It is known that objects p1 and p2 can't be null.*/

void taskThree(Scanner sc){
    System.out.print("First person name: ");
    String name1 = sc.nextLine();
    System.out.print("First person age: ");
    int age1 = sc.nextInt();
    Person p1 = new Person(name1,age1);

    sc.nextLine();

    System.out.print("Second person name: ");
    String name2 = sc.nextLine();
    System.out.print("Second person age: ");
    int age2 = sc.nextInt();
    Person p2 = new Person(name2,age2);

    System.out.println("Person 1: "+p1.toString());
    System.out.println("Person 2: "+p2.toString());

    Person.changeIdentities(p1,p2);

    System.out.println("Person 1: "+p1.toString());
    System.out.println("Person 2: "+p2.toString());
}

/*
* Task 4 - Account Service (Interfaces)
Imagine an interface AccountService that is designed for keeping track of accounts and balances. It has two abstract methods:
findAccountByOwnerId(long id) takes user id and returns this user account or null in case no account was found;
countAccountsWithBalanceGreaterThan(long balance) returns the number of accounts with a balance exceeding the provided number.
There are also two classes: Account and User, each of them having several fields. The owner field of the Account class is an object of the User type. You can find the details in the provided template.
Your task is to create an AccountServiceImpl class that implements the AccountService interface and its two methods. It should have a constructor that takes an Account array which will be used for searching when either of the methods is called.For example, to find an account by the user id we need to go through all the accounts from this array and compare these accounts owners id with the given id.
* */
void tasKFour(Scanner sc){
    Random r = new Random();
    AccountService service = new AccountServiceImpl();
    String[][] personas = {{"Maria","Pedro","Carlos","Perla","Marcela"},{"Perez","Gomez","Gonzales","Quintero","Chaval"}};
    Account[] cuentas = new Account[5];
    for(int i=0; i<5;i++){
        User u = new User(personas[0][i],personas[1][i]);
        cuentas [i] = service.createAccount(u);
        cuentas[i].deposit(r.nextLong());
        System.out.println(cuentas[i]);
    }
    System.out.println(service.findAccountByOwnerId(3L));
    System.out.println(service.countAccountsWithBalanceGreaterThan(5000L));
}
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    Scanner sc = new Scanner(System.in);
    //taskOne(sc);
    //taskTwo(sc);
    //taskThree(sc);
    //tasKFour(sc);

}
