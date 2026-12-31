package defpackage;
public abstract class yxe {
    public static final ThreadLocal a = new ThreadLocal();

    public static f64 a() {
        ThreadLocal threadLocal = a;
        f64 f64Var = (f64) threadLocal.get();
        if (f64Var == null) {
            lm0 lm0Var = new lm0(Thread.currentThread());
            threadLocal.set(lm0Var);
            return lm0Var;
        }
        return f64Var;
    }
}
