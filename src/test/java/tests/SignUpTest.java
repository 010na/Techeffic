package tests;

import base.BaseTest;
import com.github.javafaker.Faker;
import org.testng.annotations.Test;
import pages.*;

public class SignUpTest extends BaseTest {

    @Test
    public void testUserSignUp() {
        Faker faker = new Faker();

        String name = faker.name().firstName();
        String email = faker.internet().emailAddress();
        String password = faker.internet().password();
        String fname = faker.name().firstName();
        String lname = faker.name().lastName();
        String address = faker.address().streetAddress();
        String state = faker.address().state();
        String city = faker.address().city();
        String zip = faker.address().zipCode();
        String mobile = faker.phoneNumber().cellPhone();

        HomePage home = new HomePage(driver);
        home.clickSignUp();

        SignUpPage signup = new SignUpPage(driver);
        signup.fillBasicSignUp(name, email);
        signup.fillFullForm(password, fname, lname, address, state, city, zip, mobile);

        AccountPage account = new AccountPage(driver);
        account.logout();
    }
}

