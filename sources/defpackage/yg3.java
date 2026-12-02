package defpackage;
public final class yg3 extends RuntimeException {
    public final transient jz2 a;

    public yg3(jz2 jz2Var) {
        this.a = jz2Var;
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
