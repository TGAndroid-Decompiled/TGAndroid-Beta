package defpackage;
public abstract class zud {
    public static final ThreadLocal a = new ThreadLocal();

    public static ub4 a() {
        ThreadLocal threadLocal = a;
        ub4 ub4Var = (ub4) threadLocal.get();
        if (ub4Var == null) {
            nn0 nn0Var = new nn0(Thread.currentThread());
            threadLocal.set(nn0Var);
            return nn0Var;
        }
        return ub4Var;
    }
}
