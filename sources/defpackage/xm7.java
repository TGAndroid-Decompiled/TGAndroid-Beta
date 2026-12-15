package defpackage;
public final class xm7 extends Exception {
    public final byte a;

    public xm7(String str, Throwable th) {
        super(str, th);
        z6f.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public xm7(String str, int i) {
        super(str);
        z6f.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
