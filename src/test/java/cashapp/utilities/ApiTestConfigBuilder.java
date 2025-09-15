package cashapp.utilities;


import cashapp.session.BaseSimulationSession;
import io.gatling.javaapi.http.HttpProtocolBuilder;
import java.util.Map;
import java.util.ResourceBundle;

import static io.gatling.javaapi.http.HttpDsl.http;
import static cashapp.utilities.ApiTestConstants.Headers.*;

/**
 * Generic builder for API test configurations supporting all endpoints
 */
public class ApiTestConfigBuilder extends BaseSimulationSession{

    private final ResourceBundle UserManagementroutes;
    private final ResourceBundle bankingRoutes;
    private final ResourceBundle savingsRoutes;
    private final ResourceBundle topupRoutes;


    public ApiTestConfigBuilder() {
        this.UserManagementroutes = ResourceBundle.getBundle("UserManagementApi");
        this.bankingRoutes = ResourceBundle.getBundle("BankingServicesApi");
        this.savingsRoutes = ResourceBundle.getBundle("SavingsServices");
        this.topupRoutes = ResourceBundle.getBundle("TopupApi");

    }

    /**
     * Build HTTP protocol configuration
     */
    public HttpProtocolBuilder buildHttpProtocol() {
        return http
                .baseUrl(getBaseUrl())
                .acceptHeader(ACCEPT)
                .contentTypeHeader(CONTENT_TYPE);
    }

    /**
     * Build common headers with dynamic authentication
     * NOTE: Tokens should be dynamically generated using OtpTokenManager
     */
    public Map<CharSequence, String> buildHeaders() {
        return Map.ofEntries(
                Map.entry(PINCODE_TOKEN, "#{pincodeToken}"), // Dynamic from session
                Map.entry(AUTHORIZATION, "#{authToken}"),     // Dynamic from session (includes Bearer prefix)
                Map.entry(X_API_KEY, EnvConfig.getXApiKey())  // API key from .env file
        );
    }





    /**
     * Build headers without authentication (for public endpoints)
     */
    public Map<CharSequence, String> buildPublicHeaders() {
        return Map.ofEntries(
                Map.entry("Accept", ACCEPT),
                Map.entry("Content-Type", CONTENT_TYPE),
                Map.entry(X_API_KEY, EnvConfig.getXApiKey()) // API key from .env file
        );
    }

    /**
     * Build admin headers with dynamic authentication and additional permissions
     */
    public Map<CharSequence, String> buildAdminHeaders() {
        return Map.ofEntries(
                Map.entry(PINCODE_TOKEN, "#{pincodeToken}"), // Dynamic from session
                Map.entry(AUTHORIZATION, "#{authToken}"),    // Dynamic from session
                Map.entry(X_API_KEY, EnvConfig.getXApiKey()) // API key from .env file
        );
    }





    /**
     * Build usermanagement service endpoint with path parameter replacement
     */
    public String buildUsermanagementEndpoint(String endpointKey, Map<String, String> pathParams) {
        String endpoint = UserManagementroutes.getString(endpointKey);

        if (pathParams != null) {
            for (Map.Entry<String, String> param : pathParams.entrySet()) {
                endpoint = endpoint.replace("{" + param.getKey() + "}", param.getValue());
            }
        }

        return endpoint;
    }


    /**
     * Build banking service endpoint with path parameter replacement
     */
    public String buildBankingEndpoint(String endpointKey, Map<String, String> pathParams) {
        String endpoint = bankingRoutes.getString(endpointKey);

        if (pathParams != null) {
            for (Map.Entry<String, String> param : pathParams.entrySet()) {
                endpoint = endpoint.replace("{" + param.getKey() + "}", param.getValue());
            }
        }

        return endpoint;
    }




    /**
     * Build savings service endpoint with path parameter replacement
     */
    public String buildSavingsEndpoint(String endpointKey, Map<String, String> pathParams) {
        String endpoint = savingsRoutes.getString(endpointKey);

        if (pathParams != null) {
            for (Map.Entry<String, String> param : pathParams.entrySet()) {
                endpoint = endpoint.replace("{" + param.getKey() + "}", param.getValue());
            }
        }

        return endpoint;
    }


    /**
     * Build Topup service endpoint with path parameter replacement
     */
    public String buildTopupEndpoint(String endpointKey, Map<String, String> pathParams) {
        String endpoint = topupRoutes.getString(endpointKey);

        if (pathParams != null) {
            for (Map.Entry<String, String> param : pathParams.entrySet()) {
                endpoint = endpoint.replace("{" + param.getKey() + "}", param.getValue());
            }
        }

        return endpoint;
    }
    }










