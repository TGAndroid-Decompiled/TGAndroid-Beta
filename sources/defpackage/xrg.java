package defpackage;
public abstract class xrg {
    public static final sa4 a;
    public static final sa4[] b;

    static {
        sa4 sa4Var = new sa4("auth_api_credentials_begin_sign_in", 9L);
        sa4 sa4Var2 = new sa4("auth_api_credentials_sign_out", 2L);
        a = sa4Var2;
        b = new sa4[]{sa4Var, sa4Var2, new sa4("auth_api_credentials_authorize", 1L), new sa4("auth_api_credentials_revoke_access", 1L), new sa4("auth_api_credentials_save_password", 4L), new sa4("auth_api_credentials_get_sign_in_intent", 6L), new sa4("auth_api_credentials_save_account_linking_token", 3L), new sa4("auth_api_credentials_get_phone_number_hint_intent", 3L)};
    }
}
