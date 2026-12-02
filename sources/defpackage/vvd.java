package defpackage;
public abstract class vvd {
    public static final bb4 a;
    public static final bb4[] b;

    static {
        bb4 bb4Var = new bb4("wallet", 1L);
        bb4 bb4Var2 = new bb4("wallet_biometric_auth_keys", 1L);
        bb4 bb4Var3 = new bb4("wallet_payment_dynamic_update", 2L);
        a = bb4Var3;
        b = new bb4[]{bb4Var, bb4Var2, bb4Var3, new bb4("wallet_1p_initialize_buyflow", 1L), new bb4("wallet_warm_up_ui_process", 1L), new bb4("wallet_get_setup_wizard_intent", 4L), new bb4("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
