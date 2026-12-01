package defpackage;
public final class wj7 extends Exception {
    public final byte a;

    public wj7(String str, Throwable th) {
        super(str, th);
        x1f.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public wj7(String str, int i) {
        super(str);
        x1f.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
