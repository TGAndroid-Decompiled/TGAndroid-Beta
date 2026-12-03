package defpackage;
public abstract class zwb {
    public static final ThreadLocal a = new ThreadLocal();

    public static b74 a() {
        ThreadLocal threadLocal = a;
        b74 b74Var = (b74) threadLocal.get();
        if (b74Var == null) {
            ol0 ol0Var = new ol0(Thread.currentThread());
            threadLocal.set(ol0Var);
            return ol0Var;
        }
        return b74Var;
    }
}
