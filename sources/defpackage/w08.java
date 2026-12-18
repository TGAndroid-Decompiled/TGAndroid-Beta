package defpackage;
public final class w08 extends RuntimeException {
    public Throwable a;

    @Override
    public final Throwable getCause() {
        return this.a;
    }
}
