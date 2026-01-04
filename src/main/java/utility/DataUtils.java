package utility;

import com.github.javafaker.Faker;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class DataUtils {

    static Faker faker = new Faker();

    public static String getRandomFirstName() {
        return faker.name().firstName();
    }

    public static String getRandomLastName() {
        return faker.name().lastName();
    }

    public static Integer getRandomIntValue() {
        return faker.number().numberBetween(100, 999);
    }

    public static boolean getRandomBooleanValue() {
        return faker.bool().bool();
    }

    public static String getRandomAdditionalNeeds() {
        return faker.food().dish();
    }

    public static String getRandomCheckInDate() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return simpleDateFormat.format(faker.date().past(30, TimeUnit.DAYS));
    }

    public static String getRandomCheckOutDate() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return simpleDateFormat.format(faker.date().future(30, TimeUnit.DAYS));
    }
}
