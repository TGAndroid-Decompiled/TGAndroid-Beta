package defpackage;
public final class zm7 extends Exception {
    public final byte a;

    public zm7(String str, Throwable th) {
        super(str, th);
        dvh.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public zm7(String str, int i) {
        super(str);
        dvh.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
