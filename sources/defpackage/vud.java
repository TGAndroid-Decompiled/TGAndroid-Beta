package defpackage;
public abstract class vud {
    public static final ha4 a;
    public static final ha4[] b;

    static {
        ha4 ha4Var = new ha4("wallet", 1L);
        ha4 ha4Var2 = new ha4("wallet_biometric_auth_keys", 1L);
        ha4 ha4Var3 = new ha4("wallet_payment_dynamic_update", 2L);
        a = ha4Var3;
        b = new ha4[]{ha4Var, ha4Var2, ha4Var3, new ha4("wallet_1p_initialize_buyflow", 1L), new ha4("wallet_warm_up_ui_process", 1L), new ha4("wallet_get_setup_wizard_intent", 4L), new ha4("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
