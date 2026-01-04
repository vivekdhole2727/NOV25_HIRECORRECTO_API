package constants;

import java.io.File;

public class FilePaths {
    public static final String APP_CONFIG_FILE = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main" + File.separator + "resources" + File.separator + "config" + File.separator + "config" + File.separator + "appConfig.properties";

    public static final String SCHEMA_VALIDATOR_DIR = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "resources" + File.separator + "schemaFiles" + File.separator;
    public static final String CREATE_BOOKING_SCHEMA = SCHEMA_VALIDATOR_DIR + "createBookingResponseSchema.json";
    public static final String GET_ALL_BOOKINGS_SCHEMA = SCHEMA_VALIDATOR_DIR + "getAllBookingIDsResponseSchema.json";
    public static final String UPDATE_BOOKING_SCHEMA = SCHEMA_VALIDATOR_DIR + "updateBookingResponseSchema.json";
    public static final String PARTIAL_UPDATE_BOOKING_SCHEMA = SCHEMA_VALIDATOR_DIR + "partialUpdateBookingResponseSchema.json";


}
