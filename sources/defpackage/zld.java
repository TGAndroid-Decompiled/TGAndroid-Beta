package defpackage;
public abstract class zld {
    public static final j94 a;
    public static final j94 b;
    public static final j94[] c;

    static {
        j94 j94Var = new j94("GET_CREDENTIAL", 1L);
        a = j94Var;
        j94 j94Var2 = new j94("CREDENTIAL_REGISTRY", 1L);
        j94 j94Var3 = new j94("CLEAR_REGISTRY", 2L);
        j94 j94Var4 = new j94("CLEAR_CREATION_OPTIONS", 1L);
        j94 j94Var5 = new j94("CLEAR_CREDENTIAL_STATE", 1L);
        j94 j94Var6 = new j94("CREATE_CREDENTIAL", 3L);
        b = j94Var6;
        c = new j94[]{j94Var, j94Var2, j94Var3, j94Var4, j94Var5, j94Var6, new j94("REGISTER_CREATION_OPTIONS", 1L), new j94("REGISTER_EXPORT", 1L), new j94("IMPORT_CREDENTIALS", 1L), new j94("SIGNAL_CREDENTIAL_STATE", 1L), new j94("CLEAR_EXPORT", 1L), new j94("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new j94("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new j94("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
