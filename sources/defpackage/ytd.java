package defpackage;
public abstract class ytd {
    public static final vb4 a;
    public static final vb4 b;
    public static final vb4[] c;

    static {
        vb4 vb4Var = new vb4("GET_CREDENTIAL", 1L);
        a = vb4Var;
        vb4 vb4Var2 = new vb4("CREDENTIAL_REGISTRY", 1L);
        vb4 vb4Var3 = new vb4("CLEAR_REGISTRY", 2L);
        vb4 vb4Var4 = new vb4("CLEAR_CREATION_OPTIONS", 1L);
        vb4 vb4Var5 = new vb4("CLEAR_CREDENTIAL_STATE", 1L);
        vb4 vb4Var6 = new vb4("CREATE_CREDENTIAL", 3L);
        b = vb4Var6;
        c = new vb4[]{vb4Var, vb4Var2, vb4Var3, vb4Var4, vb4Var5, vb4Var6, new vb4("REGISTER_CREATION_OPTIONS", 1L), new vb4("REGISTER_EXPORT", 1L), new vb4("IMPORT_CREDENTIALS", 1L), new vb4("SIGNAL_CREDENTIAL_STATE", 1L), new vb4("CLEAR_EXPORT", 1L), new vb4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new vb4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new vb4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
