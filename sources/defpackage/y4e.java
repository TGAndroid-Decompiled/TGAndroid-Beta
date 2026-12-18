package defpackage;
public abstract class y4e {
    public static final lf4 a;
    public static final lf4 b;
    public static final lf4[] c;

    static {
        lf4 lf4Var = new lf4("GET_CREDENTIAL", 1L);
        a = lf4Var;
        lf4 lf4Var2 = new lf4("CREDENTIAL_REGISTRY", 1L);
        lf4 lf4Var3 = new lf4("CLEAR_REGISTRY", 2L);
        lf4 lf4Var4 = new lf4("CLEAR_CREATION_OPTIONS", 1L);
        lf4 lf4Var5 = new lf4("CLEAR_CREDENTIAL_STATE", 1L);
        lf4 lf4Var6 = new lf4("CREATE_CREDENTIAL", 3L);
        b = lf4Var6;
        c = new lf4[]{lf4Var, lf4Var2, lf4Var3, lf4Var4, lf4Var5, lf4Var6, new lf4("REGISTER_CREATION_OPTIONS", 1L), new lf4("REGISTER_EXPORT", 1L), new lf4("IMPORT_CREDENTIALS", 1L), new lf4("SIGNAL_CREDENTIAL_STATE", 1L), new lf4("CLEAR_EXPORT", 1L), new lf4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new lf4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new lf4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
