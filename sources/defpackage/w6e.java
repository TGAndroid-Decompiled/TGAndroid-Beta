package defpackage;
public abstract class w6e {
    public static final pg4 a;
    public static final pg4[] b;

    static {
        pg4 pg4Var = new pg4("auth_api_credentials_begin_sign_in", 9L);
        pg4 pg4Var2 = new pg4("auth_api_credentials_sign_out", 2L);
        a = pg4Var2;
        b = new pg4[]{pg4Var, pg4Var2, new pg4("auth_api_credentials_authorize", 1L), new pg4("auth_api_credentials_revoke_access", 1L), new pg4("auth_api_credentials_save_password", 4L), new pg4("auth_api_credentials_get_sign_in_intent", 6L), new pg4("auth_api_credentials_save_account_linking_token", 3L), new pg4("auth_api_credentials_get_phone_number_hint_intent", 3L)};
    }
}
