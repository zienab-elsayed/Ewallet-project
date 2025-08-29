package Implementation;

import Model.Account;

import java.util.Map;
import java.util.Objects;
import java.util.Scanner;

public class ApplicationServiceImpl implements ApplicationService {
    Scanner input = new Scanner(System.in);
    AccountServiceImpl accountSer = new AccountServiceImpl();
    ValidationServiceImpl validationService= new ValidationServiceImpl();
    @Override
    public void startApp() {
        int counter = 0;
        System.out.println("----------- Welcome Sir ---------------");
        while (true) {
            boolean isExit = false;
            System.out.println("Please Enter the service you want :) ");
            System.out.println(" 1-Login \n 2-Signup \n 3-Exit");

            int choice = input.nextInt();
            switch (choice) {
                case 1:
                    login();
                    break;
                case 2:
                    signup();
                    break;
                case 3:
                    isExit = true;
                    System.out.println("Thank you for using our service :) ");
                    break;
                default:
                    System.out.println("Invalid Input Try Again :(");
                    counter++;
            }
            if (isExit) {
                break;
            }
            if (counter == 4) {
                System.out.println("Sorry :( ,Try later");
                break;
            }
            break;
        }
    }


    private void signup() {
        int attempts = 0;
        int MAX_ATTEMPTS = 4;

        while (attempts < MAX_ATTEMPTS) {
            System.out.println("Enter your username: ");
            String username = input.next();
            boolean isValidUser = validationService.isUserNameValid(username);
            if (!isValidUser) {
                System.out.println("The username is not correct");
                attempts++;
                continue; // يطلب يدخل البيانات من الاول
            }

            System.out.println("Enter your password: ");
            String password = input.next();
            boolean isValidPassword = validationService.isPasswordValid(password);
            if (!isValidPassword) {
                System.out.println("The password is not matching the rules");
                attempts++;
                continue;
            }

            System.out.println("Enter your phone number: ");
            String phoneNumber = input.next();
            boolean isValidPhone = validationService.isPhoneNumberValid(phoneNumber);
            if (!isValidPhone) {
                System.out.println("The phone number is not correct");
                attempts++;
                continue;
            }

            System.out.println("Enter your age: ");
            int age = input.nextInt();
            boolean isValidAge = validationService.isAgeValid(age);
            if (!isValidAge) {
                System.out.println("Age must be greater than or equal to 20");
                attempts++;
                continue;
            }

            // لو وصل هنا يبقى كل البيانات صح
            Account account = new Account(username, password, phoneNumber, age);
            boolean isAccountCreated = accountSer.createAccount(account);
            if (isAccountCreated) {
                System.out.println("The account was created successfully :)");
                homePage(account);
            } else {
                System.out.println("This account already exists.");
            }
            return; // نخرج من الميثود بعد ما نعمل الاكونت
        }

        // لو خلص المحاولات كلها
        System.out.println("Sorry, please try again later.");
    }



    private void login() {
        System.out.println("Enter your username ");
        String username = input.next();
        boolean isValidUser = validationService.isUserNameValid(username);
        if (!isValidUser) {
            System.out.println("the username is not correct");
        }

        System.out.println("Enter your password ");
        String password = input.next();
        boolean isValidPassword = validationService.isPasswordValid(password);
        if (!isValidPassword) {
            System.out.println("the password is not match with rules");
        }

        Account account = new Account(username, password);
        account = accountSer.getAccount(account);
        if (Objects.nonNull(account)) {
            System.out.println("Welome " + account.getUserName() + ", You are logedin");
            homePage(account);
        } else {
            System.out.println("Sorry ,the account is not exist :(");
        }

    }

    private void homePage(Account account) {

        while (true) {
            boolean isExit = false;
            System.out.println("Choose the service you want : ");
            System.out.println("1-Deposite   2-Withdraw.  3-Transfer.  4-Show account detials.  5-Change password.   6-Remove account.  7-Return to the homepage");
            int choice = input.nextInt();
            switch (choice) {
                case 1:
                    deposite(account);
                    break;
                case 2:
                    withdraw(account);
                    break;
                case 3:
                    transfer(account);
                    break;
                case 4:
                    showAccountDetails(account);
                    break;
                case 5:
                    changePassword(account);
                    break;
                case 6:
                    removeAccount(account);
                    break;
                case 7:
                    startApp();
                    break;
                default:
                    System.out.println("Invalid Choice");


            }
            if (isExit) {
                System.out.println("Choose service");
            }
            break;
        }
    }

    private void removeAccount(Account account) {
        boolean isremoved = accountSer.removeAccount(account);
        if (isremoved) {
            System.out.println("Account is removed ");
        } else {
            System.out.println("Account not found.");
        }
    }

    private void changePassword(Account account) {
        account = accountSer.findByUserName(account.getUserName());
        System.out.println("Enter the new Password ");
        String newPassword = input.next();
        account.setPassword(newPassword);
        System.out.println("Changed password is done");

    }

    private void showAccountDetails(Account account) {
        Map<String, Object> details = Map.of(
                "Username", account.getUserName(),
                "Balance", account.getBalance(),
                "Age", account.getAge(),
                "Password", account.getPassword(),
                "PhoneNumber", account.getPhoneNumber()

        );

        details.forEach((k, v) -> System.out.println(k + " : " + v));
    }

    private void transfer(Account account) {

        System.out.println("Please enter the resiever account");
        String receiverUserName = input.next();

        Account receiver = null;
        try {
            receiver = accountSer.findByUserName(receiverUserName);
            System.out.println("Enter the amount");
            double amount = input.nextDouble();
            boolean issuccess = accountSer.transfer(account, receiver, amount);
            if (issuccess) {
                System.out.println("the transformation is done and your balance = " + account.getBalance());
                System.out.println("the reciver balance =  " + receiver.getBalance());

            } else {
                System.out.println("Sorry , your balance is not enough");
            }
        } catch (Exception e) {
            System.out.println("The recieverAccount is not exist");
        }

    }

    private void withdraw(Account account) {
        System.out.println("Please enter amount ");
        double amount = input.nextFloat();
        boolean isWithdraw = accountSer.withdraw(account, amount);
        if (isWithdraw) {
            System.out.println("the withdraw is done and your balance = " + account.getBalance());

        } else {
            System.out.println("Sorry , your balance is not enough");
        }
    }

    private void deposite(Account account) {
        System.out.println("Please enter amount ");
        double amount = input.nextDouble();
        boolean isDeposite = accountSer.deposit(account, amount);
        if (isDeposite) {
            System.out.println("the deposite opearation is done ,your balance = " + account.getBalance());

        } else {
            System.out.println("the operation id fialed");
        }
    }


}