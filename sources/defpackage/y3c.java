package defpackage;
public abstract class y3c {
    public static final ThreadLocal a = new ThreadLocal();

    public static v74 a() {
        ThreadLocal threadLocal = a;
        v74 v74Var = (v74) threadLocal.get();
        if (v74Var == null) {
            zl0 zl0Var = new zl0(Thread.currentThread());
            threadLocal.set(zl0Var);
            return zl0Var;
        }
        return v74Var;
    }
}
