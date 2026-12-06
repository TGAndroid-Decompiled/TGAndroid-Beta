package defpackage;
public abstract class xyb {
    public static final ThreadLocal a = new ThreadLocal();

    public static e74 a() {
        ThreadLocal threadLocal = a;
        e74 e74Var = (e74) threadLocal.get();
        if (e74Var == null) {
            ul0 ul0Var = new ul0(Thread.currentThread());
            threadLocal.set(ul0Var);
            return ul0Var;
        }
        return e74Var;
    }
}
