package cashapp.session;

import cashapp.utilities.EnvConfig;
import io.gatling.javaapi.core.ChainBuilder;

import java.text.DecimalFormat;
import java.time.Duration;

import static io.gatling.javaapi.core.CoreDsl.exec;
import static io.gatling.javaapi.http.HttpDsl.flushCookieJar;

public abstract class BaseSimulationSession {
    // ========== CENTRALIZED CONFIGURATION ==========

    protected static final String COUNTRY = System.getProperty("country", "gh");
    protected static final String ENVIRONMENT = System.getProperty("environment", "stg");
    protected static final int USERS = Integer.parseInt(System.getProperty("users", "1"));
    protected static final String TEST_TYPE = System.getenv("TEST_TYPE");
    protected static final Duration TEST_DURATION = Duration.ofSeconds(Integer.parseInt(System.getenv("DURATION")));



    // ========== GETTER METHODS ==========

    protected static String getCountry() { return COUNTRY; }
    protected static String getEnvironment() { return ENVIRONMENT; }
    protected static String getTest_Type() { return TEST_TYPE; }
    protected static int getUsers() { return USERS; }
    protected static Duration getDurationMinutes() { return TEST_DURATION; }
    protected static String getBaseUrl() { return EnvConfig.getBaseUrl(COUNTRY, ENVIRONMENT);};



    private static final DecimalFormat df = new DecimalFormat("0.00");

    public static ChainBuilder initSession =
            exec(flushCookieJar())
                    .exec(session -> session.set("bearertoken", ""))
                    .exec(session -> session.set("baseurl", ""))
                    .exec(session -> session.set("pincodetoken", ""))
                    .exec(session -> session.set("userid", ""))
                    .exec(session -> session.set("kycid", ""))
                    .exec(session -> session.set("phonenumber", ""))
                    .exec(session -> session.set("paymentmethodid", ""))
                    .exec(session -> session.set("country", ""))
                    .exec(session -> session.set("pincode", ""))
                    .exec(session -> session.set("nationalid", ""))
                    .exec(session -> session.set("questionid", ""))
                    .exec(session -> session.set("question", ""))
                    .exec(session -> session.set("otp", ""))
                    .exec(session -> session.set("deviceid", ""))
                    .exec(session -> session.set("issuer", ""))
                    .exec(session -> session.set("kochavaid", ""))
                    .exec(session -> session.set("appsflyer", ""))
                    .exec(session -> session.set("installmentscount", 0))
                    .exec(session -> session.set("sessionid", ""))
                    .exec(session -> session.set("platform", ""))
                    .exec(session -> session.set("firstrepaymentdate", ""))
                    .exec(session -> session.set("maxloanamount", 0.0))
                    .exec(session -> session.set("minloanamount", 0.0))
                    .exec(session -> session.set("fullname", ""))
                    .exec(session -> session.set("loanid", ""))
                    .exec(session -> session.set("repayamount", 0.0))
                    .exec(session -> session.set("productname", ""))
                    .exec(session -> session.set("defaultrepaydays", 0))
                    .exec(session -> session.set("xapikey", ""))
                    .exec(session -> session.set("referralcode", ""))
                    .exec(session -> session.set("loanleveltotest", ""))
                    .exec(session -> session.set("forbiddenrepaydates", java.util.Collections.emptyList()))
                    .exec(session -> session.set("resettoken", ""))
                    .exec(session -> session.set("bankingplatformid", ""))
                    .exec(session -> session.set("maxdepositamount", 0.0))
                    .exec(session -> session.set("mindepositamount", 0.0))
                    .exec(session -> session.set("savingsid", ""));


}
