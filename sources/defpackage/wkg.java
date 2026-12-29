package defpackage;
public abstract class wkg {
    public static final tc4 a;
    public static final tc4 b;
    public static final tc4[] c;

    static {
        tc4 tc4Var = new tc4("GET_CREDENTIAL", 1L);
        a = tc4Var;
        tc4 tc4Var2 = new tc4("CREDENTIAL_REGISTRY", 1L);
        tc4 tc4Var3 = new tc4("CLEAR_REGISTRY", 2L);
        tc4 tc4Var4 = new tc4("CLEAR_CREATION_OPTIONS", 1L);
        tc4 tc4Var5 = new tc4("CLEAR_CREDENTIAL_STATE", 1L);
        tc4 tc4Var6 = new tc4("CREATE_CREDENTIAL", 3L);
        b = tc4Var6;
        c = new tc4[]{tc4Var, tc4Var2, tc4Var3, tc4Var4, tc4Var5, tc4Var6, new tc4("REGISTER_CREATION_OPTIONS", 1L), new tc4("REGISTER_EXPORT", 1L), new tc4("IMPORT_CREDENTIALS", 1L), new tc4("SIGNAL_CREDENTIAL_STATE", 1L), new tc4("CLEAR_EXPORT", 1L), new tc4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new tc4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new tc4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
