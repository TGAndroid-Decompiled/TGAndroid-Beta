package defpackage;
public abstract class xrd {
    public static final ib4 a;
    public static final ib4 b;
    public static final ib4[] c;

    static {
        ib4 ib4Var = new ib4("CLIENT_TELEMETRY", 1L);
        a = ib4Var;
        ib4 ib4Var2 = new ib4("CLIENT_NOTIFICATION_TELEMETRY", 1L);
        b = ib4Var2;
        c = new ib4[]{ib4Var, ib4Var2};
    }
}
