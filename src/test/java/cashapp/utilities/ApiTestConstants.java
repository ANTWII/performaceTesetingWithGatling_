package cashapp.utilities;
/**
 * Constants for API test endpoints organized by modules
 */
public class ApiTestConstants {

    public static class Headers {
        public static final String ACCEPT = "application/json";
        public static final String CONTENT_TYPE = "application/json";
        public static final String AUTHORIZATION = "Authorization";
        public static final String BEARER_PREFIX = "Bearer ";
        public static final String PINCODE_TOKEN = "x-pincode-token";
        public static final String X_API_KEY = "x-api-key";
    }

    public static class UsersEndpoints {
        public static final String GET_USER_BY_JWT = "get_GetUserByJwt";
        public static final String CREATE_USER = "post_CreateUser";
        public static final String GET_USER = "get_GetUser";
        public static final String UPDATE_USER = "put_UpdateUser";
        public static final String UPDATE_PROFILE_PICTURE = "post_UpdateProfilePicture";
        public static final String DELETE_PROFILE_PICTURE = "delete_DeleteProfilePicture";
        public static final String GET_USER_KYC_VERIFIED = "get_GetUserKycVerified";
        public static final String GET_cashapp_USERS_FROM_CONTACTS = "post_GetcashappUsersFromContacts";
        public static final String UPDATE_USER_LOCATION = "post_UpdateUserLocation";
        public static final String DISABLE_USER = "post_DisableUser";
        public static final String UPDATE_SECURITY_QUESTION = "put_Update_Security_Question";
        public static final String CREATE_SECURITY_QUESTION = "post_create_Security_Question";
        public static final String DISABLE_USER_ALT = "post_Disable_user";
    }

    public static class UssdEndpoints {
        public static final String GET_LOGIN_STATUS = "get_GetLoginStatus";
        public static final String VALIDATE_PINCODE_USSD = "post_ValidatePinCode_USSD";
        public static final String EXTERNAL_USSD_LOGIN = "post_ExternalUSSDLogin";
        public static final String GENERATE_OTP = "post_GenerateOTP";
    }

    public static class KYCEndpoints {
        public static final String GET_KYC_TEMPLATE = "get_GetKycTemplate";
        public static final String LIST_KYC = "get_ListKyc";
        public static final String CREATE_USER_KYC = "post_CreateUserKyc";
        public static final String GET_USER_KYC = "get_GetUserKyc";
        public static final String UPDATE_USER_KYC = "put_UpdateUserKyc";
        public static final String UPLOAD_KYC_FILE = "post_UploadKycFile";
        public static final String UPDATE_USER_KYC_V2 = "put_UpdateUserKyc_V2";
    }

    public static class KYBEndpoints {
        public static final String GET_KYB_SURVEY = "get_GetKybSurvey";
        public static final String CREATE_KYB_SURVEY = "post_CreateKybSurvey";
        public static final String GET_AB_TESTING_RESULTS = "get_GetABTestingResults";
        public static final String GET_KYB_SCORE_DOCUMENTS = "get_GetKybScoreDocuments";
        public static final String CREATE_SUBMIT_KYB_SCORE_DOCUMENTS = "post_CreateSubmitKybScoreDocuments";
    }

    public static class PaymentMethodEndpoints {
        public static final String LIST_PAYMENT_METHODS = "get_ListPaymentMethods";
        public static final String CREATE_USER_PAYMENT_METHOD = "post_CreateUserPaymentMethod";
        public static final String GET_PAYMENT_METHOD_BY_ID = "get_GetPaymentMethodById";
        public static final String UPDATE_PAYMENT_METHOD = "put_UpdatePaymentMethod";
        public static final String REMOVE_PAYMENT_METHOD_BY_ID = "delete_RemovePaymentMethodById";
    }

    public static class SurveyEndpoints {
        public static final String CREATE_SURVEY = "post_CreateSurvey";
        public static final String GET_SURVEY_QUESTIONS = "get_GetSurvey_Questions";
        public static final String GET_SURVEY_USER_ID = "get_GetSurvey_UserID";
        public static final String CREATE_SURVEY_V2 = "post_CreateSurvey_V2";
        public static final String UPDATE_SURVEY_V2 = "post_UpdateSurvey_V2";
    }

    public static class ScoreEndpoints {
        public static final String GET_SCORE_STATE = "get_GetScoreState";
        public static final String UPDATE_SCORE_ACTION = "put_UpdateScoreAction";
        public static final String UPDATE_SCORE_DOCUMENTS = "post_UpdateScoreDocuments";
    }

    public static class ChangePincodeEndpoints {
        public static final String VALIDATE_CHANGE_PINCODE = "post_ValidateChangePincode";
        public static final String SET_CHANGE_PINCODE = "put_SetChangePincode";
    }

    public static class AuthEndpoints {
        public static final String VALIDATE_PINCODE = "post_ValidatePincode";
        public static final String UPDATE_PINCODE = "put_UpdatePincode";
        public static final String PINCODE_ACCESS = "post_PincodeAccess";
        public static final String VALIDATE_USER_IDENTITY = "post_ValidateUserIdentityBeforeResettingPincode";
        public static final String CHALLENGE = "get_Challenge";
        public static final String CREATE_EXTERNAL_INTEGRATION_TOKEN = "post_CreateUserExternalIntegrationToken";
        public static final String PINCODE_RESET = "post_PincodeReset";
        public static final String GET_RESET_LINK_DETAILS = "get_GetResetLinkDetails";
        public static final String CREATE_RESET_LINK_DETAILS = "post_CreateResetLinkDetails";
        public static final String VALIDATE_LINK = "post_ValidateLink";
    }

    public static class AdminEndpoints {
        public static final String GET_USER_cashapp_SCORE_ACTIONS = "get_GetUsercashappScoreActions";
        public static final String GET_USER_PAYMENT_METHOD = "get_GetUserPaymentMethod";
        public static final String GET_USER_ATTEMPTS = "get_GetUserAttempts";
        public static final String GET_USER_SEARCH = "get_GetUserSearch";
        public static final String UPDATE_USER_BANKING_PLATFORM_ID = "put_UpdateUserBankingPlatformId";
        public static final String RESET_USER_PINCODE = "post_ResetUserPincode";
    }

    public static class OtpEndpoints {
        public static final String VERIFY_OTP = "post_VerifyOtp";
    }

    public static class LoansEndpoints {
        public static final String GET_LOAN_LIMITS = "get_GetLoanLimits";
        public static final String GET_LOAN_CONFIG = "get_GetLoanConfig";
        public static final String GET_LOAN_BY_ID = "get_GetLoan_LoanID";
        public static final String GET_LOANS = "get_GetLoans";
        public static final String CREATE_LOAN = "post_CreateLoan";
        public static final String DISBURSE_LOAN = "post_DisburseLoan_LoanID";
        public static final String REPAY_LOAN = "post_RepayLoan";
        public static final String GET_LOAN_AGREEMENT = "get_GetLoanAgreement";
        public static final String WITHDRAW_LOAN = "put_WithdrawLoan";
        public static final String GET_INSTALLMENTS_SCHEDULE = "post_InstallmentsSchedule";
        public static final String DISBURSE_LOAN_CLIENTS = "post_DisburseLoan_Clients";
        public static final String REPAY_LOAN_CLIENTS = "post_RepayLoan_Clients";
    }
}
