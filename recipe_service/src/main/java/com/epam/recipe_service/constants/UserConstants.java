package com.epam.recipe_service.constants;

public class UserConstants {
        public static final String PASSWORD_MISMATCH_ERROR = "Your Password and Confirm Password does not matched.";
        public static final String USER_NOT_FOUND_ERROR = "User Not Found";
        public static final String INVALID_OTP_ERROR = "Invalid OTP";
        public static final String OTP_EXPIRED_ERROR = "OTP expired";
        public static final String PASSWORD_RESET_TOKEN_NOT_FOUND_ERROR = "Password reset token not found";
        public static final Integer OTP_EXPIRY_MINUTES = 5;
        public static final String TOKEN_TYPE = "Bearer";
        public static final String FROM_ALIAS = "RecipeService";
        public static final String REPLY_TO_ADDRESS = "support@support.com";
        public static final String USER_NOT_FOUND_MESSAGE = "User not found in database records";
        public static final String ISSUER = "Epam Systems Inc.";
        public static final long TOKEN_EXPIRATION_TIME = 5; // in minutes
        public static final String SCOPES_CLAIM_KEY = "scope";
        public static final String OTP_CREATED_MESSAGE = "OTP created and sent successfully to your mail account";
        public static final String OTP_RESENT_MESSAGE = "OTP resent successfully to your mail account";
        public static final String OTP_VERIFIED_MESSAGE = "OTP verified";
        public static final String PASSWORD_MISMATCH_MESSAGE = "New password and confirm password do not match";
        public static final String PASSWORD_RESET_SUCCESS_MESSAGE = "Password reset successfully";
        public static final String MAIL_PROPERTIES_NOT_FOUND = "Sorry, unable to find mail.properties";
        public static final String MAIL_PROPERTIES_FILE = "mail.properties";
        public static final String MAIL_USERNAME_PROP = "mail.username";
        public static final String MAIL_PASSWORD_PROP = "mail.password";
        public static final String FIRST_NAME_BLANK = "First Name should not be blank.";
        public static final String NAME_LENGTH = "Length Should not exceed 20 character";
        public static final String LAST_NAME_BLANK = "Last Name should not be blank.";
        public static final String EMAIL_VALID = "Email should be valid.";
        public static final String EMAIL_BLANK = "Email should not be blank.";
        public static final String PHONE_BLANK = "Phone Number should not be blank.";
        public static final String PHONE_INVALID = "Phone number is not valid.";
        public static final String PASSWORD_BLANK = "Password should not be blank.";
        public static final String PASSWORD_COMPLEXITY = "Password must contain one digit, one lower case letter, one upper case letter, one special character '@#$%^&+=', and be at least 8 characters long.";
        public static final String CONFIRM_PASSWORD_BLANK = "Confirm Password should not be blank.";
        public static final String ROLES_BLANK = "Roles should not be blank.";
        public static final String OTP_BLANK = "OTP should not be blank.";
        public static final String OTP_PATTERN = "OTP must be a 6-digit number.";
        public static final String WELCOME_SUBJECT = "Welcome to Recipe Services";
        public static final String WELCOME_BODY = "Thank you for registering with the Recipe Platform.";
        public static final String OTP_SUBJECT = "Your OTP for Password Reset";
        public static final String OTP_BODY_PREFIX = "Your OTP for password reset is: ";


}
