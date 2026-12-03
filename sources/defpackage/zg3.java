package defpackage;
public final class zg3 extends RuntimeException {
    public final transient kz2 a;

    public zg3(kz2 kz2Var) {
        this.a = kz2Var;
    }

    @Override
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override
    public final String getLocalizedMessage() {
        return this.a.toString();
    }
}
