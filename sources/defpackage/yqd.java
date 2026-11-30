package defpackage;
public final class yqd extends Throwable {
    public final byte a;

    public yqd(String str, byte b) {
        super(str);
        this.a = b;
    }

    @Override
    public final Throwable fillInStackTrace() {
        byte b = this.a;
        return this;
    }
}
